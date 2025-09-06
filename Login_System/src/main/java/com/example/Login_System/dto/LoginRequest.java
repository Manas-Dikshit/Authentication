package com.example.Login_System.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

    @NotBlank
    @Email
    public String email;

    @NotBlank
    public String password;
}
