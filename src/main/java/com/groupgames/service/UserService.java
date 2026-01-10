package com.groupgames.service;

import com.groupgames.dto.LoginRequest;
import com.groupgames.dto.LoginResponse;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final JwtService jwtService;

    public UserService(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        // TODO: Add actual authentication logic here
        String token = jwtService.generateToken(request.getPhone());
        return new LoginResponse(token, request.getPhone(), "Login successful");
    }
}
