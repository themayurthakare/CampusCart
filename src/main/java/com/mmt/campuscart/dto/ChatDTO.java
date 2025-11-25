package com.mmt.campuscart.dto;

import lombok.Data;
import java.util.List;
//create
@Data
public class ChatDTO {
    private String id;
    private List<String> participants;
    private List<MessageResponseDTO> messages;
}

