package com.fitfusion.service;

import com.fitfusion.dto.request.CreateWorkoutRequest;
import com.fitfusion.entity.WorkoutPlan;

import java.util.List;

public interface WorkoutService {

    WorkoutPlan createWorkout(CreateWorkoutRequest request);

    WorkoutPlan getWorkoutById(Long id);

    List<WorkoutPlan> getAllWorkouts();

    List<WorkoutPlan> getUserWorkouts(Long userId);

    WorkoutPlan updateWorkout(Long id, WorkoutPlan workoutPlan);

    void deleteWorkout(Long id);

}