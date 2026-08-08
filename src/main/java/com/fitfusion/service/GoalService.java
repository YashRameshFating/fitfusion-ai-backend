package com.fitfusion.service;

import com.fitfusion.entity.Goal;

import java.util.List;

public interface GoalService {
    Goal createGoal(Goal goal);
    Goal updateGoal(Long id,Goal goal);
    void deleteGoal(Long id);
    Goal getGoalById(Long id);
    List<Goal> getAllGoals();
    List<Goal> getGoalsByUser(Long userId);
}
