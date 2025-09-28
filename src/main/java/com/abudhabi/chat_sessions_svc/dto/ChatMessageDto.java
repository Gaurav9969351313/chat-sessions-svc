package com.abudhabi.chat_sessions_svc.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatMessageDto {
    private Long id;
    
    @NotBlank(message = "Session ID is required")
    private String sessionId;
    
    @NotBlank(message = "Sender is required")
    private String sender;
    
    @NotBlank(message = "Content is required")
    private String content;
    
    private String context;
    
    @NotNull
    private Integer sequenceNumber;
    
    private LocalDateTime createdAt;
}
