package com.abudhabi.chat_sessions_svc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.abudhabi.chat_sessions_svc.dto.ChatMessageDto;
import com.abudhabi.chat_sessions_svc.dto.CreateMessageRequest;
import com.abudhabi.chat_sessions_svc.dto.PageResponse;
import com.abudhabi.chat_sessions_svc.service.ChatMessageService;
import com.abudhabi.chat_sessions_svc.util.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions/{sessionId}/messages")
@Tag(name = "Chat Messages", description = "Chat message management APIs")
public class ChatMessageController {

    @Autowired
    private ChatMessageService messageService;

    @Operation(summary = "Create a new message in a chat session")
    @PostMapping
    public ResponseEntity<ApiResponse<ChatMessageDto>> createMessage(
            @Parameter(description = "Session ID") @PathVariable String sessionId,
            @Valid @RequestBody CreateMessageRequest request) {
        ChatMessageDto message = messageService.createMessage(sessionId, request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(message, "Message created successfully"));
    }

    @Operation(summary = "Get all messages for a chat session")
    @GetMapping
    public ResponseEntity<ApiResponse<List<ChatMessageDto>>> getSessionMessages(
            @Parameter(description = "Session ID") @PathVariable String sessionId) {
        List<ChatMessageDto> messages = messageService.getSessionMessages(sessionId);
        return ResponseEntity.ok(ApiResponse.success(messages));
    }

    @Operation(summary = "Get paginated messages for a chat session")
    @GetMapping("/paginated")
    public ResponseEntity<ApiResponse<PageResponse<ChatMessageDto>>> getSessionMessagesPaginated(
            @Parameter(description = "Session ID") @PathVariable String sessionId,
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<ChatMessageDto> messages = messageService.getSessionMessages(sessionId, page, size);
        return ResponseEntity.ok(ApiResponse.success(messages));
    }
}