package com.example.Login_System.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "admin_master")
@Getter
@Setter
public class AdminMaster {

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
}