package com.example.Question_Bank.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;

@Entity
@Table(name = "\"user_role\"", schema = "qb")
public class UserRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long roleId;

    private Boolean isActive;

    private LocalDateTime created;

    private LocalDateTime updated;

}
