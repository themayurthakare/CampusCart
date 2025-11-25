package com.mmt.campuscart.dto;

import lombok.Data;
import java.util.List;

@Data
public class MessageDTO {
    private String senderId;
    private String text;
    private List<String> attachments;
}

