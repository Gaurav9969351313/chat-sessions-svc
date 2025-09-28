package com.abudhabi.chat_sessions_svc.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abudhabi.chat_sessions_svc.entity.ChatMessage;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    
    List<ChatMessage> findBySessionSessionIdOrderBySequenceNumber(String sessionId);
    
    Page<ChatMessage> findBySessionSessionIdOrderBySequenceNumber(String sessionId, Pageable pageable);
    
    @Query("SELECT MAX(m.sequenceNumber) FROM ChatMessage m WHERE m.session.sessionId = :sessionId")
    Integer findMaxSequenceNumberBySessionId(@Param("sessionId") String sessionId);
    
    Long countBySessionSessionId(String sessionId);
    
    void deleteBySessionSessionId(String sessionId);
}
