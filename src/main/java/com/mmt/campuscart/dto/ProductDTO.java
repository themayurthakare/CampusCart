package com.mmt.campuscart.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ProductDTO {
    private String id;
    private String sellerId;
    private String title;
    private String description;
    private String category;
    private Double price;
    private String condition;
    private String department;
    private List<String> images;
    private String status;
    private LocalDateTime createdAt;
}

