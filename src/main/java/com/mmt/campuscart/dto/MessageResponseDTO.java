package com.mmt.campuscart.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MessageResponseDTO {
    private String senderId;
    private String text;
    private List<String> attachments;
    private LocalDateTime sentAt;
}

