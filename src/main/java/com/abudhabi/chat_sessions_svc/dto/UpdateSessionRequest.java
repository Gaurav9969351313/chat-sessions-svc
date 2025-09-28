package com.abudhabi.chat_sessions_svc.dto;

import lombok.Data;

@Data
public class UpdateSessionRequest {
    private String title;
    private String description;
    private Boolean favorite;

    
}
