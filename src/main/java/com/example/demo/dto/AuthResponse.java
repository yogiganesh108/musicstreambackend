package com.example.demo.dto;

import com.example.demo.model.Role.RoleName;

public class AuthResponse {
    private String token;
    private String username;
    private String email;
    private RoleName role;
    private Long userId;

    public AuthResponse(String token, String username, String email, RoleName role, Long userId) {
        this.token = token;
        this.username = username;
        this.email = email;
        this.role = role;
        this.userId = userId;
    }

    // Getters and Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public RoleName getRole() { return role; }
    public void setRole(RoleName role) { this.role = role; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
