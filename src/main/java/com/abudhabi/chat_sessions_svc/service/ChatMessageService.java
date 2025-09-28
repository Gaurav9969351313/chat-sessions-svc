package com.abudhabi.chat_sessions_svc.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abudhabi.chat_sessions_svc.dto.ChatMessageDto;
import com.abudhabi.chat_sessions_svc.dto.CreateMessageRequest;
import com.abudhabi.chat_sessions_svc.dto.PageResponse;
import com.abudhabi.chat_sessions_svc.entity.ChatMessage;
import com.abudhabi.chat_sessions_svc.entity.ChatSession;
import com.abudhabi.chat_sessions_svc.exception.ResourceNotFoundException;
import com.abudhabi.chat_sessions_svc.repository.ChatMessageRepository;
import com.abudhabi.chat_sessions_svc.repository.ChatSessionRepository;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private static final Logger logger = LoggerFactory.getLogger(ChatMessageService.class);

    private final ChatMessageRepository messageRepository;

    private final ChatSessionRepository sessionRepository;

    @Transactional
    public ChatMessageDto createMessage(String sessionId, CreateMessageRequest request) {
        ChatSession session = sessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found: " + sessionId));

        Integer nextSequenceNumber = messageRepository.findMaxSequenceNumberBySessionId(sessionId);
        nextSequenceNumber = (nextSequenceNumber == null) ? 1 : nextSequenceNumber + 1;

        ChatMessage message = new ChatMessage(
                session,
                request.getSender(),
                request.getContent(),
                request.getContext(),
                nextSequenceNumber
        );

        message = messageRepository.save(message);
        logger.info("Created new message in session: {} with sequence: {}", sessionId, nextSequenceNumber);

        return convertToDto(message);
    }

    public List<ChatMessageDto> getSessionMessages(String sessionId) {
        // Verify session exists
        if (!sessionRepository.existsBySessionId(sessionId)) {
            throw new ResourceNotFoundException("Session not found: " + sessionId);
        }

        List<ChatMessage> messages = messageRepository.findBySessionSessionIdOrderBySequenceNumber(sessionId);
        return messages.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public PageResponse<ChatMessageDto> getSessionMessages(String sessionId, int page, int size) {
        // Verify session exists
        if (!sessionRepository.existsBySessionId(sessionId)) {
            throw new ResourceNotFoundException("Session not found: " + sessionId);
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<ChatMessage> messagePage = messageRepository.findBySessionSessionIdOrderBySequenceNumber(sessionId, pageable);

        List<ChatMessageDto> content = messagePage.getContent().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return new PageResponse<>(
                content,
                messagePage.getNumber(),
                messagePage.getSize(),
                messagePage.getTotalElements(),
                messagePage.getTotalPages(),
                messagePage.isFirst(),
                messagePage.isLast()
        );
    }

    private ChatMessageDto convertToDto(ChatMessage message) {
        ChatMessageDto dto = new ChatMessageDto();
        dto.setId(message.getId());
        dto.setSessionId(message.getSession().getSessionId());
        dto.setSender(message.getSender());
        dto.setContent(message.getContent());
        dto.setContext(message.getContext());
        dto.setSequenceNumber(message.getSequenceNumber());
        dto.setCreatedAt(message.getCreatedAt());
        return dto;
    }
}
