package com.vlad.userservice.service;

import com.vlad.userservice.dto.auth.AuthRequest;
import com.vlad.userservice.dto.auth.AuthResponse;
import com.vlad.userservice.dto.auth.RegisterRequest;

public interface AuthService {
    AuthResponse login(AuthRequest authRequest);

    void register(RegisterRequest registerRequest);
}
