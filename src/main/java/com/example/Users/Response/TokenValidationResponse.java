package com.example.Users.Response;
import com.example.Users.entities.Rol;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TokenValidationResponse {
    private boolean valid;
    private Long userId;
    private String email;
    private String role;
}