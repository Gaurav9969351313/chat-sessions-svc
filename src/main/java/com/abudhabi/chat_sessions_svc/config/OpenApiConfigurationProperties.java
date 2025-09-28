package com.abudhabi.chat_sessions_svc.config;
import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ConfigurationProperties(prefix = "com.abudhabi.chatsessions.open-api")
public class OpenApiConfigurationProperties {
		private boolean enabled;
		private String title;
		private String apiVersion;
		private String description;

}