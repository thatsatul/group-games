package com.groupgames.controller;

import com.groupgames.dto.DummyUserRequest;
import com.groupgames.dto.DummyUserResponse;
import com.groupgames.service.DummyUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dummy-user")
public class DummyUserController {

    private final DummyUserService dummyUserService;

    public DummyUserController(DummyUserService dummyUserService) {
        this.dummyUserService = dummyUserService;
    }

    @PostMapping
    public ResponseEntity<DummyUserResponse> createDummyUser(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody DummyUserRequest request) {
        
        String token = authHeader.startsWith("Bearer ") ? authHeader.substring(7) : authHeader;
        DummyUserResponse response = dummyUserService.createDummyUser(token, request);
        return ResponseEntity.ok(response);
    }
}
