package com.abudhabi.chat_sessions_svc.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.abudhabi.chat_sessions_svc.entity.UserPlanMapping;

import jakarta.transaction.Transactional;

@Repository
public interface UserPlanMappingRepository extends JpaRepository<UserPlanMapping, Long> {

    /**
     * Deactivates the current plan for the specified user.
     * 
     * @param userId The unique identifier of the user
     */
    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(nativeQuery = true, value = """
        UPDATE user_plan_mappings
        SET is_active = false
        WHERE user_id = ?1 and is_active = true
        """)
    void deactivateCurrentPlan(final long userId);

    /**
     * Retrieves the active plan for the specified user.
     * 
     * @param userId The unique identifier of the user
     * @return The active plan mapping for the user
     */
    @Query(nativeQuery = true, value = """
        SELECT * FROM tbl_user_plan_mappings
        WHERE user_id = ?1 AND is_active = true
        """)
    UserPlanMapping getActivePlan(final long userId);

    /**
     * Checks if the specified plan is active for the given user.
     * 
     * @param userId The unique identifier of the user
     * @param planId The unique identifier of the plan
     * @return true if the plan is active for the user, false otherwise
     */
    @Query(value = """
        SELECT COUNT(id) = 1 FROM UserPlanMapping
        WHERE isActive = true
        AND userId = ?1
        AND planId = ?2
        """)
    boolean isActivePlan(final long userId, final long planId);

}
