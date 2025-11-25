package com.mmt.campuscart.dto;

import lombok.Data;
import java.util.List;

@Data
public class WishlistDTO {
    private String id;
    private String userId;
    private List<String> productIds;
}

