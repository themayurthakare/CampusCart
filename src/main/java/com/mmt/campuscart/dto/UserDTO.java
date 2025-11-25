package com.mmt.campuscart.dto;


import lombok.Data;

@Data
public class UserDTO {
    private String id;
    private String name;
    private String email;
    private String role;
    private String department;
    private Integer graduationYear;
    private String profileImage;
    private String phone;
}
