package com.groupgames.service;

import com.groupgames.dto.AuthResponse;
import com.groupgames.dto.LoginRequest;
import com.groupgames.dto.LoginResponse;
import com.groupgames.model.User;
import com.groupgames.model.UserAuth;
import com.groupgames.repository.UserRepository;
import com.groupgames.repository.UserAuthRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    private static final int TOKEN_EXPIRY_DAYS = 1;

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final UserAuthRepository userAuthRepository;

    public UserService(JwtService jwtService, UserRepository userRepository, UserAuthRepository userAuthRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.userAuthRepository = userAuthRepository;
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
        Optional<UserAuth> userAuthOpt = userAuthRepository.findByToken(token);

        if (userAuthOpt.isEmpty()) {
            return AuthResponse.failure("Token not found");
        }

        UserAuth userAuth = userAuthOpt.get();

        if (userAuth.getExpiresAt().isBefore(LocalDateTime.now())) {
            return AuthResponse.failure("Token has expired");
        }

        User user = userAuth.getUser();

        // Cross-check userId from JWT with user in database
        try {
            Long tokenUserId = jwtService.getUserIdFromToken(token);
            if (!user.getId().equals(tokenUserId)) {
                return AuthResponse.failure("Token userId mismatch");
            }
        } catch (Exception e) {
            return AuthResponse.failure("Invalid token");
        }

        AuthResponse.UserInfo userInfo = new AuthResponse.UserInfo(user.getId(), user.getPhone());

        return AuthResponse.success(userInfo);
    }
}
