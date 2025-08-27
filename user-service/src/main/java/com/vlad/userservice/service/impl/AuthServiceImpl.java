package com.vlad.userservice.service.impl;

import com.vlad.userservice.dto.auth.AuthRequest;
import com.vlad.userservice.dto.auth.AuthResponse;
import com.vlad.userservice.dto.auth.RegisterRequest;
import com.vlad.userservice.model.Role;
import com.vlad.userservice.model.User;
import com.vlad.userservice.repository.UserRepository;
import com.vlad.userservice.security.JwtTokenProvider;
import com.vlad.userservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public AuthResponse login(AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()
                )
        );
        String token = jwtTokenProvider.generateToken(authentication.getName());
        long expiresIn = jwtTokenProvider.getJwtProperties().getExpiration();
        String refreshToken = jwtTokenProvider.generateRefreshToken(authentication.getName());

        return AuthResponse.withToken(token, expiresIn, refreshToken);
    }

    @Override
    public void register(RegisterRequest registerRequest) {
        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new IllegalArgumentException("Username is already in use");
        }
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new IllegalArgumentException("Email is already in use");
        }
        User user = User.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(Role.USER)
                .build();
        userRepository.save(user);
    }
}
