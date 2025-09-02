package com.example.Question_Bank.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
@Email(message = "Invalid email format")
@NotBlank(message = "Email is Required")
    private String email;

@NotBlank(message = "Password is Required")
    private String password;
}
