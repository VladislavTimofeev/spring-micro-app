package com.vlad.userservice.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private long expiresIn;
    private String message;

    public static AuthResponse withToken(String token, long expiresIn) {
        return new AuthResponse(token, expiresIn, null);
    }

    public static AuthResponse withMessage(String message) {
        return new AuthResponse(null, 0, message);
    }
}
