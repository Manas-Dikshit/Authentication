package com.example.Login_System.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String phoneNumber;
    private String department;

    @Column(unique = true, nullable = false)
    private String collegeId;

    private String role;  // ROLE_ADMIN | ROLE_FACULTY | ROLE_SUPER_ADMIN

    private String password;

    private boolean enabled = true;
}