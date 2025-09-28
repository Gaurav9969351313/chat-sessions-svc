
package com.abudhabi.chat_sessions_svc.exception;

import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@ControllerAdvice
public class StaticResourceExceptionHandler {
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<String> handleNoHandlerFound(NoHandlerFoundException ex) {
        // Suppress missing static resource errors by returning 204 No Content
        if (ex.getRequestURL().endsWith("favicon.ico") || ex.getRequestURL().matches(".*\\.(css|js|png|jpg|jpeg|gif|svg)$")) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("");
        }
        // For other missing resources, you can customize the response as needed
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Resource not found");
    }
}