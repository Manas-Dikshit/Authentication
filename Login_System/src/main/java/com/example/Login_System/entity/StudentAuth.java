package com.example.Login_System.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "students_auth")
@Getter
@Setter
public class StudentAuth {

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

    private String password;
}