package com.example.demo.dto;

import com.example.demo.model.Role;

public class SignupRequest {
    private String fullname;
    private String email;
    private String password;
    private Role.RoleName role;

    public String getFullname() {
        return fullname;
    }
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public Role.RoleName getRole() {
        return role;
    }
    public void setRole(Role.RoleName role) {
        this.role = role;
    }
}
