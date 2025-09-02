package com.example.Question_Bank.controller;

import com.example.Question_Bank.dto.GetUserDTO;
import com.example.Question_Bank.dto.UserDto;
import com.example.Question_Bank.service.impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        UserDto user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/getallusers")
    public ResponseEntity<List<GetUserDTO>> getAllUsers(){
        List<GetUserDTO> allUsers= userService.getAllUsers();
        return ResponseEntity.ok(allUsers);
    }

}
