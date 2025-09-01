package com.example.Users.controllers;

import com.example.Users.Requests.RegisterRequest;
import com.example.Users.Response.TokenResponse;
import com.example.Users.Response.TokenValidationResponse;
import com.example.Users.entities.LoginRequest;
import com.example.Users.services.impl.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/register")
    public ResponseEntity<TokenResponse> register(@RequestBody final RegisterRequest request) {
        final TokenResponse token = service.register(request);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody final LoginRequest request) {
        final TokenResponse token = service.login(request);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/refresh")
    public TokenResponse refreshToken(@RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return service.refreshToken(authHeader);
    }

    @GetMapping("/authenticate")
    public TokenValidationResponse authenticate(@RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader) {
        return service.validateToken(authHeader);
    }
}