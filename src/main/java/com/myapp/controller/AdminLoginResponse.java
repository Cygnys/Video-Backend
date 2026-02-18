package com.myapp.controller;

public class AdminLoginResponse {
    private String token;
    private String adminName;

    public AdminLoginResponse(String token, String adminName) {
        this.token = token;
        this.adminName = adminName;
    }

    public String getToken() {
        return token;
    }

    public String getAdminName() {
        return adminName;
    }
}

