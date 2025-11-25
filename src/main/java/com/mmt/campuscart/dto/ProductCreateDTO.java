package com.mmt.campuscart.dto;

import lombok.Data;
import java.util.List;

@Data
public class ProductCreateDTO {
    private String title;
    private String description;
    private String category;
    private Double price;
    private String condition;
    private String department;
    private List<String> images;
}

