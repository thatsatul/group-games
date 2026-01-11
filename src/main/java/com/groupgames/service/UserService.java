package com.groupgames.service;

import com.groupgames.dto.AuthResponse;
import com.groupgames.dto.LoginRequest;
import com.groupgames.dto.LoginResponse;
import com.groupgames.dto.TokenValidationResult;
import com.groupgames.model.User;
import com.groupgames.model.UserAuth;
import com.groupgames.repository.UserRepository;
import com.groupgames.repository.UserAuthRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private static final int TOKEN_EXPIRY_DAYS = 1;

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final UserAuthRepository userAuthRepository;
    private final TokenValidationService tokenValidationService;

    public UserService(JwtService jwtService, UserRepository userRepository, 
                       UserAuthRepository userAuthRepository, TokenValidationService tokenValidationService) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.userAuthRepository = userAuthRepository;
        this.tokenValidationService = tokenValidationService;
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByPhone(request.getPhone())
                .orElseGet(() -> {
                    User newUser = new User(request.getPhone(), request.getPassword());
                    return userRepository.save(newUser);
                });

        String token = jwtService.generateToken(user.getId(), user.getPhone());
        
        LocalDateTime expiresAt = LocalDateTime.now().plusDays(TOKEN_EXPIRY_DAYS);
        UserAuth userAuth = new UserAuth(user, token, expiresAt);
        userAuthRepository.save(userAuth);

        return new LoginResponse(token, user.getPhone(), "Login successful");
    }

    public AuthResponse validateToken(String token) {
        TokenValidationResult validation = tokenValidationService.validateToken(token);

        if (!validation.isValid()) {
            return AuthResponse.failure(validation.getErrorMessage());
        }

        User user = validation.getUser();
        AuthResponse.UserInfo userInfo = new AuthResponse.UserInfo(user.getId(), user.getPhone());

        return AuthResponse.success(userInfo);
    }
}
