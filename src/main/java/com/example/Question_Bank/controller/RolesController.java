package com.example.Question_Bank.controller;

import com.example.Question_Bank.dto.GetRole;
import com.example.Question_Bank.dto.UserDto;
import com.example.Question_Bank.service.impl.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.PrimitiveIterator;

@RestController
@RequestMapping("/api/role")
public class RolesController {
    @Autowired
    private RoleService roleService;

    @GetMapping("/allroles")
    public ResponseEntity<List<GetRole>> getAllRoles (){
       List<GetRole> getRole= roleService.getAllRole();
        return ResponseEntity.ok(getRole);
    }


}
