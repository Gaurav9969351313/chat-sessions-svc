package com.abudhabi.chat_sessions_svc.service;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abudhabi.chat_sessions_svc.dto.ChatSessionDto;
import com.abudhabi.chat_sessions_svc.dto.CreateSessionRequest;
import com.abudhabi.chat_sessions_svc.dto.PageResponse;
import com.abudhabi.chat_sessions_svc.dto.UpdateSessionRequest;
import com.abudhabi.chat_sessions_svc.entity.ChatSession;
import com.abudhabi.chat_sessions_svc.exception.ResourceNotFoundException;
import com.abudhabi.chat_sessions_svc.repository.ChatMessageRepository;
import com.abudhabi.chat_sessions_svc.repository.ChatSessionRepository;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatSessionService {

    private static final Logger logger = LoggerFactory.getLogger(ChatSessionService.class);

    private final ChatSessionRepository sessionRepository;
    private final ChatMessageRepository messageRepository;

    @Transactional
    public ChatSessionDto createSession(CreateSessionRequest request) {
        String sessionId = UUID.randomUUID().toString();
        
        ChatSession session = new ChatSession(sessionId, request.getUserId(), request.getTitle());
        session.setDescription(request.getDescription());
        
        session = sessionRepository.save(session);
        logger.info("Created new chat session: {}", sessionId);
        
        return convertToDto(session);
    }

    public ChatSessionDto getSession(String sessionId) {
        ChatSession session = sessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found: " + sessionId));
        
        return convertToDto(session);
    }

    public List<ChatSessionDto> getUserSessions(String userId) {
        List<ChatSession> sessions = sessionRepository.findByUserIdOrderByCreatedAtDesc(userId);
        return sessions.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public PageResponse<ChatSessionDto> getUserSessions(String userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ChatSession> sessionPage = sessionRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable);
        
        List<ChatSessionDto> content = sessionPage.getContent().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        
        return new PageResponse<ChatSessionDto>(
                content,
                sessionPage.getNumber(),
                sessionPage.getSize(),
                sessionPage.getTotalElements(),
                sessionPage.getTotalPages(),
                sessionPage.isFirst(),
                sessionPage.isLast()
        );
    }

    public List<ChatSessionDto> getFavoriteSessions(String userId) {
        List<ChatSession> sessions = sessionRepository.findByUserIdAndFavoriteOrderByCreatedAtDesc(userId, true);
        return sessions.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public ChatSessionDto updateSession(String sessionId, UpdateSessionRequest request) {
        ChatSession session = sessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found: " + sessionId));

        if (request.getTitle() != null) {
            session.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            session.setDescription(request.getDescription());
        }
        if (request.getFavorite() != null) {
            session.setFavorite(request.getFavorite());
        }

        session = sessionRepository.save(session);
        logger.info("Updated chat session: {}", sessionId);
        
        return convertToDto(session);
    }

    @Transactional
    public void deleteSession(String sessionId) {
        ChatSession session = sessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found: " + sessionId));

        messageRepository.deleteBySessionSessionId(sessionId);
        sessionRepository.delete(session);
        logger.info("Deleted chat session and its messages: {}", sessionId);
    }

    public List<ChatSessionDto> searchSessions(String userId, String titleQuery) {
        List<ChatSession> sessions = sessionRepository.findByUserIdAndTitleContaining(userId, titleQuery);
        return sessions.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private ChatSessionDto convertToDto(ChatSession session) {
        ChatSessionDto dto = new ChatSessionDto();
        dto.setId(session.getId());
        dto.setSessionId(session.getSessionId());
        dto.setUserId(session.getUserId());
        dto.setTitle(session.getTitle());
        dto.setDescription(session.getDescription());
        dto.setFavorite(session.isFavorite());
        dto.setCreatedAt(session.getCreatedAt());
        dto.setUpdatedAt(session.getUpdatedAt());
        
        // Get message count
        Long messageCount = messageRepository.countBySessionSessionId(session.getSessionId());
        dto.setMessageCount(messageCount);
        
        return dto;
    }
}