package com.example.Question_Bank.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "\"role\"", schema = "qb")
@Getter
@Setter
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     private String name;
     @Column(name = "is_active")
     private  Boolean isActive;
     private LocalDateTime created;
     private LocalDateTime updated;

}
