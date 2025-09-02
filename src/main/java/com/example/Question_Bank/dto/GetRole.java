package com.example.Question_Bank.dto;

import com.example.Question_Bank.entity.Role;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class GetRole {
    private Long id;
    private String name;
    private  Boolean isActive;
    private LocalDateTime created;
    private LocalDateTime updated;

    public GetRole(Role role) {
        this.name = role.getName();
        this.id = role.getId();
        this.isActive = role.getIsActive();
        this.created = role.getCreated();
        this.updated = role.getUpdated();
    }
}
