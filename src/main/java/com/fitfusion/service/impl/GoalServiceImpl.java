package com.fitfusion.service.impl;

import com.fitfusion.entity.Goal;
import com.fitfusion.entity.User;
import com.fitfusion.exception.ResourceNotFoundException;
import com.fitfusion.repository.GoalRepository;
import com.fitfusion.repository.UserRepository;
import com.fitfusion.service.GoalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GoalServiceImpl implements GoalService {
    private final GoalRepository goalRepository;
    private final UserRepository userRepository;


    @Override
    public Goal createGoal(Goal goal) {
        User user=userRepository.findById(goal.getUser().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
        goal.setUser(user);
        return goalRepository.save(goal) ;
    }

    @Override
    public Goal updateGoal(Long id, Goal goal) {
       Goal existingGoal=goalRepository.findById(id)
               .orElseThrow(() ->
                       new ResourceNotFoundException("Goal not found"));
        existingGoal.setGoalName(goal.getGoalName());
        existingGoal.setTargetWeight(goal.getTargetWeight());
        existingGoal.setTargetDate(goal.getTargetDate());
        existingGoal.setCompleted(goal.getCompleted());

        return goalRepository.save(existingGoal);
    }

    @Override
    public void deleteGoal(Long id) {
        Goal existUser=goalRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User not found"));
           goalRepository.delete(existUser);
    }

    @Override
    public Goal getGoalById(Long id) {
        Goal goal=goalRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Goal not found"));

        return goal;

    }

    @Override
    public List<Goal> getAllGoals() {
        return goalRepository.findAll();
    }

    @Override
    public List<Goal> getGoalsByUser(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("user not found"));
       return goalRepository.findByUserId(userId);

    }
}
