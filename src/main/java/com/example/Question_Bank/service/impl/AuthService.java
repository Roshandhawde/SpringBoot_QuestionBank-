package com.example.Question_Bank.service.impl;

import com.example.Question_Bank.dto.LoginRequest;
import com.example.Question_Bank.dto.LoginResponse;
import com.example.Question_Bank.dto.SignInRequest;
import com.example.Question_Bank.dto.SignInResponse;

public interface AuthService {


    LoginResponse login(LoginRequest request);
SignInResponse signIn(SignInRequest request);
}
