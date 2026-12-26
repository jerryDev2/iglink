package com.example.demo.dto;

public class AdminProfileResponse {

    private String email;
    private String username;

    public AdminProfileResponse(String email, String username) {
        this.email = email;
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }
}