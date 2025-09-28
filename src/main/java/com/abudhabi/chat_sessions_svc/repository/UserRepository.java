package com.abudhabi.chat_sessions_svc.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abudhabi.chat_sessions_svc.entity.User;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Boolean existsByEmailId(final String emailId);

	Optional<User> findByEmailId(final String emailId);

}