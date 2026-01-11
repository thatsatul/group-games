package com.groupgames.service;

import com.groupgames.dto.DummyUserRequest;
import com.groupgames.dto.DummyUserResponse;
import com.groupgames.model.DummyUser;
import com.groupgames.model.User;
import com.groupgames.model.UserAuth;
import com.groupgames.repository.DummyUserRepository;
import com.groupgames.repository.UserAuthRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class DummyUserService {

    private final DummyUserRepository dummyUserRepository;
    private final UserAuthRepository userAuthRepository;
    private final JwtService jwtService;

    public DummyUserService(DummyUserRepository dummyUserRepository,
                            UserAuthRepository userAuthRepository, JwtService jwtService) {
        this.dummyUserRepository = dummyUserRepository;
        this.userAuthRepository = userAuthRepository;
        this.jwtService = jwtService;
    }

    public DummyUserResponse createDummyUser(String token, DummyUserRequest request) {
        // Validate token exists in database
        Optional<UserAuth> userAuthOpt = userAuthRepository.findByToken(token);
        if (userAuthOpt.isEmpty()) {
            return new DummyUserResponse(null, null, null, null, "Invalid token");
        }

        UserAuth userAuth = userAuthOpt.get();

        // Check if token is expired
        if (userAuth.getExpiresAt().isBefore(LocalDateTime.now())) {
            return new DummyUserResponse(null, null, null, null, "Token has expired");
        }

        // Extract userId from JWT and cross-check
        Long tokenUserId;
        try {
            tokenUserId = jwtService.getUserIdFromToken(token);
        } catch (Exception e) {
            return new DummyUserResponse(null, null, null, null, "Invalid token");
        }

        if (!userAuth.getUser().getId().equals(tokenUserId)) {
            return new DummyUserResponse(null, null, null, null, "Token userId mismatch");
        }

        // Get user from token
        User user = userAuth.getUser();

        // Create dummy user
        DummyUser dummyUser = new DummyUser(request.getFirstName(), request.getLastName(), user);
        DummyUser saved = dummyUserRepository.save(dummyUser);

        return new DummyUserResponse(
                saved.getId(),
                saved.getFirstName(),
                saved.getLastName(),
                user.getId(),
                "Dummy user created successfully"
        );
    }
}
