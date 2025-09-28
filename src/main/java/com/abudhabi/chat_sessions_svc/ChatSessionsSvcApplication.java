package com.abudhabi.chat_sessions_svc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import lombok.extern.slf4j.Slf4j;

@EnableJpaAuditing
@EnableWebSecurity
@SpringBootApplication
@Slf4j
public class ChatSessionsSvcApplication {
	// http://localhost:8081/swagger-ui/index.html
	public static void main(String[] args) {
		var context = SpringApplication.run(ChatSessionsSvcApplication.class, args);
		var env = context.getEnvironment();
		String appName = env.getProperty("spring.application.name", "Application");
		String port = env.getProperty("server.port", "8080");
		String localUrl = "http://localhost:" + port;
        String[] profiles = env.getActiveProfiles();
        String profileInfo = profiles.length > 0 ? String.join(", ", profiles) : "default";
        log.info("--------------------------------------------------------------");
        log.info("\tApplication '{}' is running!", appName);
        log.info("\t------------------------------------------------------");
        log.info("\tUrl:      \t{}", localUrl);
        log.info("\tProfile(s): \t{}", profileInfo);
        log.info("--------------------------------------------------------------");
	}
}
