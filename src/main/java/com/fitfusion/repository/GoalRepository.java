package com.fitfusion.repository;

import com.fitfusion.entity.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GoalRepository extends JpaRepository<Goal, Long> {

    List<Goal> findByUserId(Long userId);

    long countByUserIdAndCompletedFalse(Long userId);
    long countByUserIdAndCompletedTrue(Long userId);

}