package com.abudhabi.chat_sessions_svc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.abudhabi.chat_sessions_svc.dto.ChatSessionDto;
import com.abudhabi.chat_sessions_svc.dto.CreateSessionRequest;
import com.abudhabi.chat_sessions_svc.dto.PageResponse;
import com.abudhabi.chat_sessions_svc.dto.UpdateSessionRequest;
import com.abudhabi.chat_sessions_svc.service.ChatSessionService;
import com.abudhabi.chat_sessions_svc.util.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions")
@Tag(name = "Chat Sessions", description = "Chat session management APIs")
public class ChatSessionController {

    @Autowired
    private ChatSessionService sessionService;

    @Operation(summary = "Create a new chat session")
    @PostMapping
    public ResponseEntity<ApiResponse<ChatSessionDto>> createSession(
            @Valid @RequestBody CreateSessionRequest request) {
        ChatSessionDto session = sessionService.createSession(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(session, "Session created successfully"));
    }

    @Operation(summary = "Get a chat session by ID")
    @GetMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<ChatSessionDto>> getSession(
            @Parameter(description = "Session ID") @PathVariable String sessionId) {
        ChatSessionDto session = sessionService.getSession(sessionId);
        return ResponseEntity.ok(ApiResponse.success(session));
    }

    @Operation(summary = "Get all sessions for a user")
    @GetMapping
    public ResponseEntity<ApiResponse<List<ChatSessionDto>>> getUserSessions(
            @Parameter(description = "User ID") @RequestParam String userId) {
        List<ChatSessionDto> sessions = sessionService.getUserSessions(userId);
        return ResponseEntity.ok(ApiResponse.success(sessions));
    }

    @Operation(summary = "Get paginated sessions for a user")
    @GetMapping("/paginated")
    public ResponseEntity<ApiResponse<PageResponse<ChatSessionDto>>> getUserSessionsPaginated(
            @Parameter(description = "User ID") @RequestParam String userId,
            @Parameter(description = "Page number (0-based)") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "10") int size) {
        PageResponse<ChatSessionDto> sessions = sessionService.getUserSessions(userId, page, size);
        return ResponseEntity.ok(ApiResponse.success(sessions));
    }

    @Operation(summary = "Get favorite sessions for a user")
    @GetMapping("/favorites")
    public ResponseEntity<ApiResponse<List<ChatSessionDto>>> getFavoriteSessions(
            @Parameter(description = "User ID") @RequestParam String userId) {
        List<ChatSessionDto> sessions = sessionService.getFavoriteSessions(userId);
        return ResponseEntity.ok(ApiResponse.success(sessions));
    }

    @Operation(summary = "Update a chat session")
    @PutMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<ChatSessionDto>> updateSession(
            @Parameter(description = "Session ID") @PathVariable String sessionId,
            @Valid @RequestBody UpdateSessionRequest request) {
        ChatSessionDto session = sessionService.updateSession(sessionId, request);
        return ResponseEntity.ok(ApiResponse.success(session, "Session updated successfully"));
    }

    @Operation(summary = "Mark/unmark session as favorite")
    @PatchMapping("/{sessionId}/favorite")
    public ResponseEntity<ApiResponse<ChatSessionDto>> toggleFavorite(
            @Parameter(description = "Session ID") @PathVariable String sessionId,
            @Parameter(description = "Favorite status") @RequestParam boolean favorite) {
        UpdateSessionRequest request = new UpdateSessionRequest();
        request.setFavorite(favorite);
        ChatSessionDto session = sessionService.updateSession(sessionId, request);
        return ResponseEntity.ok(ApiResponse.success(session, "Favorite status updated"));
    }

    @Operation(summary = "Delete a chat session")
    @DeleteMapping("/{sessionId}")
    public ResponseEntity<ApiResponse<Void>> deleteSession(
            @Parameter(description = "Session ID") @PathVariable String sessionId) {
        sessionService.deleteSession(sessionId);
        return ResponseEntity.ok(ApiResponse.success(null, "Session deleted successfully"));
    }

    @Operation(summary = "Search sessions by title")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ChatSessionDto>>> searchSessions(
            @Parameter(description = "User ID") @RequestParam String userId,
            @Parameter(description = "Title query") @RequestParam String query) {
        List<ChatSessionDto> sessions = sessionService.searchSessions(userId, query);
        return ResponseEntity.ok(ApiResponse.success(sessions));
    }
}