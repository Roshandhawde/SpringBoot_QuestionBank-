package com.example.Question_Bank.dto;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class SignInRequest {
    private String fullName;
    private String email;
    private String institutionId;
    private String password;
    private Boolean isActive;
    private Long roleId;


}
