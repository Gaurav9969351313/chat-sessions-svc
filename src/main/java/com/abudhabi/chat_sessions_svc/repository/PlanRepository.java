package com.abudhabi.chat_sessions_svc.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.abudhabi.chat_sessions_svc.entity.Plan;


@Repository
public interface PlanRepository extends JpaRepository<Plan, Long> {

}