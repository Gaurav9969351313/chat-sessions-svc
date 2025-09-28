package com.abudhabi.chat_sessions_svc.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.abudhabi.chat_sessions_svc.service.ApiKeyAuthenticationService;

@Configuration
@ConfigurationProperties(prefix = "app.api")
public class ApiKeyConfig {
    private String key = "gauravtalele";

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
}
