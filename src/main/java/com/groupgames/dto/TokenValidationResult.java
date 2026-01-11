package com.groupgames.dto;

import com.groupgames.model.User;

public class TokenValidationResult {
    private boolean valid;
    private String errorMessage;
    private User user;

    private TokenValidationResult(boolean valid, String errorMessage, User user) {
        this.valid = valid;
        this.errorMessage = errorMessage;
        this.user = user;
    }

    public static TokenValidationResult success(User user) {
        return new TokenValidationResult(true, null, user);
    }

    public static TokenValidationResult failure(String errorMessage) {
        return new TokenValidationResult(false, errorMessage, null);
    }

    public boolean isValid() {
        return valid;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public User getUser() {
        return user;
    }
}
