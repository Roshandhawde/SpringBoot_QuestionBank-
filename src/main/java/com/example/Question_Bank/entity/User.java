package com.example.Question_Bank.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "\"user\"", schema = "qb") // because 'user' is a reserved keyword

@Getter
@Setter

public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
@Column(name="full_name")
private String fullName;

@Email
@NotBlank
@Column(unique = true)
private String email;

private String password;

@Column(name="institution_id")
private String institutionID;

@Column(name= "temp_otp")
private Long tempOtp;

@Column(name="is_active")
private Boolean isActive;

//@Column(name = "role_id")
//private byte roleId;


// Role Mapping
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "role_id")

    private Role role;




}
