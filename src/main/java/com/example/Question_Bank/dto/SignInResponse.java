package com.example.Question_Bank.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignInResponse {
    private String message;

    public SignInResponse(String message) {
        this.message = message;
    }
}
