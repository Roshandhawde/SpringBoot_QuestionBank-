package com.example.Question_Bank.dto;


import com.example.Question_Bank.entity.Role;
import com.example.Question_Bank.entity.User;
import lombok.Getter;

@Getter
public class GetUserDTO {
    private Long id;
    private String fullName;
    private String email;
    private String institutionId;
    private Long roleId;
    private String roleName;

    public GetUserDTO(User user) {
        this.id = user.getId();
        this.fullName = user.getFullName();
        this.email = user.getEmail();
        this.institutionId = user.getInstitutionID();
        this.roleId = user.getRole().getId();
        this.roleName = user.getRole().getName();
    }
}
