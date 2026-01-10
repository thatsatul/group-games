package com.groupgames.dto;

public class AuthResponse {
    private boolean valid;
    private String message;
    private UserInfo user;

    public AuthResponse() {}

    public AuthResponse(boolean valid, String message, UserInfo user) {
        this.valid = valid;
        this.message = message;
        this.user = user;
    }

    public static AuthResponse success(UserInfo user) {
        return new AuthResponse(true, "Token is valid", user);
    }

    public static AuthResponse failure(String message) {
        return new AuthResponse(false, message, null);
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public UserInfo getUser() {
        return user;
    }

    public void setUser(UserInfo user) {
        this.user = user;
    }

    public static class UserInfo {
        private Long id;
        private String phone;

        public UserInfo() {}

        public UserInfo(Long id, String phone) {
            this.id = id;
            this.phone = phone;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }
    }
}
