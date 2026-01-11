package com.groupgames.service;

import com.groupgames.dto.DummyUserRequest;
import com.groupgames.dto.DummyUserResponse;
import com.groupgames.dto.TokenValidationResult;
import com.groupgames.model.DummyUser;
import com.groupgames.model.User;
import com.groupgames.repository.DummyUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DummyUserService {

    private final DummyUserRepository dummyUserRepository;
    private final TokenValidationService tokenValidationService;

    public DummyUserService(DummyUserRepository dummyUserRepository,
                            TokenValidationService tokenValidationService) {
        this.dummyUserRepository = dummyUserRepository;
        this.tokenValidationService = tokenValidationService;
    }

    public DummyUserResponse createDummyUser(String token, DummyUserRequest request) {
        TokenValidationResult validation = tokenValidationService.validateToken(token);
        
        if (!validation.isValid()) {
            return new DummyUserResponse(null, null, null, null, validation.getErrorMessage());
        }

        User user = validation.getUser();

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

    public List<DummyUserResponse> getDummyUsersByToken(String token) {
        TokenValidationResult validation = tokenValidationService.validateToken(token);
        
        if (!validation.isValid()) {
            return List.of();
        }

        User user = validation.getUser();
        List<DummyUser> dummyUsers = dummyUserRepository.findByUser(user);

        return dummyUsers.stream()
                .map(du -> new DummyUserResponse(
                        du.getId(),
                        du.getFirstName(),
                        du.getLastName(),
                        user.getId(),
                        null
                ))
                .toList();
    }
}
