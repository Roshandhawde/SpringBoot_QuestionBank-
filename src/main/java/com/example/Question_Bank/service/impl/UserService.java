package com.example.Question_Bank.service.impl;

import com.example.Question_Bank.dto.GetUserDTO;
import com.example.Question_Bank.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto getUserById(Long id);
    List<GetUserDTO> getAllUsers();
}
