package com.example.auth_m1.dto;

public class LoginResponse {
    private String token;
    private String role;

    // ✅ Default constructor
    public LoginResponse() {}

    // ✅ Constructor with both fields
    public LoginResponse(String token, String role) {
        this.token = token;
        this.role = role;
    }

    // ✅ Getter & Setter
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
