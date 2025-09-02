package com.example.Question_Bank.dto;


import com.example.Question_Bank.entity.User;
import lombok.Getter;
import lombok.Setter;

@Getter

public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String institutionID;
    private Boolean isActive;


    // constructor or builder

    public UserDto(User user) {
        this.id = user.getId();
        this.fullName = user.getFullName();
        this.email = user.getEmail();
        this.institutionID = user.getInstitutionID();
        this.isActive = user.getIsActive();
    }

}
