package com.abudhabi.chat_sessions_svc.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abudhabi.chat_sessions_svc.entity.ChatSession;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChatSessionRepository extends JpaRepository<ChatSession, Long> {
    
    Optional<ChatSession> findBySessionId(String sessionId);
    
    List<ChatSession> findByUserIdOrderByCreatedAtDesc(String userId);
    
    Page<ChatSession> findByUserIdOrderByCreatedAtDesc(String userId, Pageable pageable);
    
    List<ChatSession> findByUserIdAndFavoriteOrderByCreatedAtDesc(String userId, boolean favorite);
    
    @Query("SELECT s FROM ChatSession s WHERE s.userId = :userId AND s.title LIKE %:title%")
    List<ChatSession> findByUserIdAndTitleContaining(@Param("userId") String userId, @Param("title") String title);
    
    boolean existsBySessionId(String sessionId);
}
