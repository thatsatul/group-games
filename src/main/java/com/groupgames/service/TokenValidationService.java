package com.groupgames.service;

import com.groupgames.dto.TokenValidationResult;
import com.groupgames.model.User;
import com.groupgames.model.UserAuth;
import com.groupgames.repository.UserAuthRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TokenValidationService {

    private final UserAuthRepository userAuthRepository;
    private final JwtService jwtService;

    public TokenValidationService(UserAuthRepository userAuthRepository, JwtService jwtService) {
        this.userAuthRepository = userAuthRepository;
        this.jwtService = jwtService;
    }

    public TokenValidationResult validateToken(String token) {
        // Validate token exists in database
        Optional<UserAuth> userAuthOpt = userAuthRepository.findByToken(token);
        if (userAuthOpt.isEmpty()) {
            return TokenValidationResult.failure("Invalid token");
        }

        UserAuth userAuth = userAuthOpt.get();

        // Check if token is expired
        if (userAuth.getExpiresAt().isBefore(LocalDateTime.now())) {
            return TokenValidationResult.failure("Token has expired");
        }

        // Extract userId from JWT and cross-check
        Long tokenUserId;
        try {
            tokenUserId = jwtService.getUserIdFromToken(token);
        } catch (Exception e) {
            return TokenValidationResult.failure("Invalid token");
        }

        User user = userAuth.getUser();
        if (!user.getId().equals(tokenUserId)) {
            return TokenValidationResult.failure("Token userId mismatch");
        }

        return TokenValidationResult.success(user);
    }

    public String extractToken(String authHeader) {
        if (authHeader == null || authHeader.isEmpty()) {
            return null;
        }
        return authHeader.startsWith("Bearer ") ? authHeader.substring(7) : authHeader;
    }
}
