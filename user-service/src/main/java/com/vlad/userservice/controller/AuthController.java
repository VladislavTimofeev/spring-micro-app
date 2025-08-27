package com.vlad.userservice.controller;

import com.vlad.userservice.dto.auth.AuthRequest;
import com.vlad.userservice.dto.auth.AuthResponse;
import com.vlad.userservice.dto.auth.RegisterRequest;
import com.vlad.userservice.security.JwtTokenProvider;
import com.vlad.userservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        return ResponseEntity.ok(authService.login(authRequest));
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
        return ResponseEntity.ok(AuthResponse.withMessage("User registered successfully"));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestParam String refreshToken) {
        if (jwtTokenProvider.validateToken(refreshToken)) {
            String username = jwtTokenProvider.getUsernameFromToken(refreshToken);
            String newAccessToken = jwtTokenProvider.generateToken(username);
            long expiresIn = jwtTokenProvider.getJwtProperties().getExpiration();

            return ResponseEntity.ok(
                    AuthResponse.withToken(newAccessToken, expiresIn, refreshToken)
            );
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(AuthResponse.withMessage("Invalid refresh token"));
    }
}
