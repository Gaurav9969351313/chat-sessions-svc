package com.abudhabi.chat_sessions_svc.entity;

import jakarta.persistence.*;
import lombok.Data;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_chat_messages")
@EntityListeners(AuditingEntityListener.class)
@Data
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private ChatSession session;

    @Column(nullable = false)
    private String sender; // USER, ASSISTANT

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(columnDefinition = "TEXT")
    private String context; // Retrieved context for RAG

    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public ChatMessage() {
    }

    public ChatMessage(ChatSession session, String sender, String content, String context, Integer nextSequenceNumber) {
        this.session = session;
        this.sender = sender;
        this.content = content;
        this.context = context;
        this.sequenceNumber = nextSequenceNumber;
    }
}