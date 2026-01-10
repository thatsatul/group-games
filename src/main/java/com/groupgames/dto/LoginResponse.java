package com.groupgames.dto;

public class LoginResponse {
    private String token;
    private String phone;
    private String message;

    public LoginResponse() {}

    public LoginResponse(String token, String phone, String message) {
        this.token = token;
        this.phone = phone;
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
