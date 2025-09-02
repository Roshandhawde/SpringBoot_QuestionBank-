package com.example.Question_Bank.service.impl;

import com.example.Question_Bank.dto.GetRole;
import com.example.Question_Bank.entity.Role;
import com.example.Question_Bank.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService{
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public List<GetRole> getAllRole (){
       List <Role> role= roleRepository.findAll();
        return role.stream()
                .map(GetRole::new) // for each Role, create a GetRole
                .collect(Collectors.toList());

    }

}
