package com.example.Login_System.dto;

public class JwtResponse {

    public String token;
    public String type = "Bearer";
    public String email;
    public String name;
    public String role;

    public JwtResponse(String token, String email, String name, String role) {
        this.token = token;
        this.email = email;
        this.name = name;
        this.role = role;
    }
}
