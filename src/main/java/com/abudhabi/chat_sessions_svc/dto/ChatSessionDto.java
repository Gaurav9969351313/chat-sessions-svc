package com.abudhabi.chat_sessions_svc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatSessionDto {
    private Long id;
    
    @NotBlank(message = "Session ID is required")
    private String sessionId;
    
    @NotBlank(message = "User ID is required")
    private String userId;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    @NotNull
    private Boolean favorite;
    
    private Long messageCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}