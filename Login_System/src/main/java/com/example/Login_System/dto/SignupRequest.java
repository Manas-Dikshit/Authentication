package com.example.Login_System.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SignupRequest {

    @NotBlank
    public String fullName;

    @NotBlank
    @Email
    public String email;

    @NotBlank
    public String phoneNumber;

    @NotBlank
    public String department;

    @NotBlank
    public String collegeId;

    @NotBlank
    public String role; // STUDENT | FACULTY | ADMIN

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters")
    public String password;
}
