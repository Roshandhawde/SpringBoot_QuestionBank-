package com.example.Question_Bank.service.impl;

import com.example.Question_Bank.dto.GetUserDTO;
import com.example.Question_Bank.dto.UserDto;
import com.example.Question_Bank.entity.User;
import com.example.Question_Bank.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return new UserDto(user);
    }

    @Override
    public List<GetUserDTO> getAllUsers(){
       List<User> users = userRepository.findAll();
       return users.stream().map(GetUserDTO::new).collect(Collectors.toCollection(ArrayList::new));
    }

}
