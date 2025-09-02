package com.example.Question_Bank.service.impl;

import com.example.Question_Bank.dto.LoginRequest;
import com.example.Question_Bank.dto.LoginResponse;
import com.example.Question_Bank.dto.SignInRequest;
import com.example.Question_Bank.dto.SignInResponse;
import com.example.Question_Bank.entity.Role;
import com.example.Question_Bank.entity.User;
import com.example.Question_Bank.repository.RoleRepository;
import com.example.Question_Bank.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UserRepository userRepository;

    private RoleRepository roleRepository;

    @Override
    public LoginResponse login(LoginRequest request){
        User user= userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new RuntimeException("User Not Found"));

        if(!user.getPassword().equals(request.getPassword())){
            throw new RuntimeException("Invalid password");
        }
        return new LoginResponse("Login successful");
    }

    @Override
    public SignInResponse signIn (SignInRequest request){
        User user= userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new RuntimeException("User Not Found"));
        Optional<Role> role = roleRepository.findById( request.getRoleId());
if(!user.getEmail().isEmpty()){
//    User newUser= new User();
//    newUser.setFullName(request.getFullName());
//    newUser.setEmail(request.getEmail());
//    newUser.setPassword(request.getPassword());
//    newUser.setRole();

}

       return new SignInResponse("thtfthxdd dvfd") ;
    }

}
