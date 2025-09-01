package com.example.Users.services.impl;

import com.example.Users.Requests.RegisterRequest;
import com.example.Users.Response.TokenResponse;
import com.example.Users.Response.TokenValidationResponse;
import com.example.Users.entities.LoginRequest;
import com.example.Users.entities.Token;
import com.example.Users.entities.Users;
import com.example.Users.repositories.RoleRepository;
import com.example.Users.repositories.TokenRepository;
import com.example.Users.repositories.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.Role;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsersRepository userRepository;
    private final RoleRepository roleRepository;
    private final AuthenticationProvider authenticationManager;
    private final TokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public TokenResponse register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("El email '" + request.getEmail() + "' ya está registrado");
        }

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("El nombre de usuario '" + request.getUsername() + "' ya está en uso");
        }

        var rol = roleRepository.findById(Math.toIntExact(request.getRolId()))
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        var user = Users.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .rol(rol)
                .build();

        var savedUser = userRepository.save(user);
        var jwtToken = jwtService.generateToken(user);
        var refreshToken = jwtService.generateRefreshToken(user);

        saveUserToken(savedUser, jwtToken);

        return new TokenResponse(jwtToken, refreshToken);
    }

    private void saveUserToken(Users user, String jwtToken) {
        var token = Token.builder()
                .user(user)
                .token(jwtToken)
                .tokenHash(jwtToken)
                .tokenType(Token.TokenType.BEARER)
                .expired(true)
                .revoked(true)
                .build();

        tokenRepository.save(token);
    }
    public TokenResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow();

        var jwtToken = jwtService.generateToken(user);
        var refreshToken = jwtService.generateRefreshToken(user);
        revokeAllUserTokens(user);

        return new TokenResponse(jwtToken, refreshToken);
    }


    private void revokeAllUserTokens(final Users user) {
        final List<Token> validUserTokens = tokenRepository
                .findAllValidTokensByUserId(user.getId());

        if (!validUserTokens.isEmpty()) {
            for (final Token token : validUserTokens) {
                token.setExpired(false);
                token.setRevoked(false);
            }
            tokenRepository.saveAll(validUserTokens);
        }
    }

    public TokenResponse refreshToken(final String authHeader) {
        if (authHeader == null || authHeader.startsWith("Bearen ")) {
            throw new IllegalArgumentException("Invalid Bearer token");
        }

        final String refreshToken = authHeader.substring( 7);
        final String userEmail = jwtService.extractUsername(refreshToken);

        if (userEmail == null) {
            throw new IllegalArgumentException("Invalid Refresh Token");
        }

        final Users user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new UsernameNotFoundException(userEmail));

        if (!jwtService.isTokenValid(refreshToken, user))
            throw new IllegalArgumentException("Invalid Refresh Token");

        final String accessToken = jwtService.generateToken(user);
        revokeAllUserTokens(user);
        saveUserToken(user, accessToken);
        return new TokenResponse(accessToken, refreshToken);
    }

    public TokenValidationResponse validateToken(String authHeader) {
            String token = authHeader.replace("Bearer ", "");

            if (!jwtService.isTokenValid(token)) {
                return new TokenValidationResponse(false, null, null, null);
            }

            String email = jwtService.extractUsername(token);

            Users user = userRepository.findByEmail(email)
                    .orElse(null);

            if (user == null) {
                return new TokenValidationResponse(false, null, null, null);
            }

            return new TokenValidationResponse(
                    true,
                    user.getId(),
                    user.getEmail(),
                    user.getRol().getName()
            );
    }
}