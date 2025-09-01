package com.example.Users.entities;

import jakarta.persistence.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "tokens")
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "token", nullable = true, length = 512)
    private String token;

    @Column(name = "token_hash", unique = true, nullable = false, length = 512)
    private String tokenHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "token_type")
    @Builder.Default
    private TokenType tokenType = TokenType.BEARER;

    @Column(name = "expired", nullable = false)
    @Builder.Default
    private boolean expired = false;

    @Column(name = "revoked", nullable = false)
    @Builder.Default
    private boolean revoked = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    // Constructor que acepta el hash del token
    public Token(String tokenHash, Users user) {
        this.tokenHash = tokenHash;
        this.user = user;
        this.expired = false;
        this.revoked = false;
        this.tokenType = TokenType.BEARER;
    }

    public boolean isExpired() {
        return expired;
    }

    public boolean isRevoked() {
        return revoked;
    }

    public boolean isValid() {
        return !expired && !revoked;
    }

    // --- ENUM interno ---
    public enum TokenType {
        BEARER
    }
}
