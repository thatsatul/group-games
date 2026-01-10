package com.groupgames.service;

import com.groupgames.dto.LoginRequest;
import com.groupgames.dto.LoginResponse;
import com.groupgames.model.User;
import com.groupgames.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    public UserService(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByPhone(request.getPhone())
                .orElseGet(() -> {
                    User newUser = new User(request.getPhone(), request.getPassword());
                    return userRepository.save(newUser);
                });

        String token = jwtService.generateToken(user.getPhone());
        return new LoginResponse(token, user.getPhone(), "Login successful");
    }
}
