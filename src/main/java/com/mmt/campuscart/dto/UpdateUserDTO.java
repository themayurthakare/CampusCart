package com.mmt.campuscart.dto;


import lombok.Data;

@Data
public class UpdateUserDTO {
    private String name;
    private String department;
    private Integer graduationYear;
    private String profileImage;
    private String phone;
}
