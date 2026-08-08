package com.fitfusion.service.impl;

import com.fitfusion.dto.request.CreateWorkoutRequest;
import com.fitfusion.entity.WorkoutPlan;
import com.fitfusion.repository.ExerciseRepository;
import com.fitfusion.repository.UserRepository;
import com.fitfusion.repository.WorkoutExerciseRepository;
import com.fitfusion.repository.WorkoutPlanRepository;
import com.fitfusion.service.WorkoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fitfusion.dto.request.WorkoutExerciseRequest;
import com.fitfusion.entity.Exercise;
import com.fitfusion.entity.User;
import com.fitfusion.entity.WorkoutExercise;
import com.fitfusion.exception.ResourceNotFoundException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkoutServiceImpl implements WorkoutService {

    private final WorkoutPlanRepository workoutPlanRepository;

    private final WorkoutExerciseRepository workoutExerciseRepository;

    private final ExerciseRepository exerciseRepository;

    private final UserRepository userRepository;

    @Override
    public WorkoutPlan createWorkout(CreateWorkoutRequest request) {


            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("User not found"));

            WorkoutPlan workoutPlan = WorkoutPlan.builder()
                    .name(request.getName())
                    .description(request.getDescription())
                    .estimatedDuration(request.getEstimatedDuration())
                    .estimatedCalories(request.getEstimatedCalories())
                    .user(user)
                    .build();

            WorkoutPlan savedWorkout = workoutPlanRepository.save(workoutPlan);

            for (WorkoutExerciseRequest exerciseRequest : request.getExercises()) {

                Exercise exercise = exerciseRepository.findById(exerciseRequest.getExerciseId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Exercise not found with id : "
                                        + exerciseRequest.getExerciseId()));

                WorkoutExercise workoutExercise = WorkoutExercise.builder()
                        .workoutPlan(savedWorkout)
                        .exercise(exercise)
                        .sets(exerciseRequest.getSets())
                        .reps(exerciseRequest.getReps())
                        .restSeconds(exerciseRequest.getRestSeconds())
                        .exerciseOrder(exerciseRequest.getExerciseOrder())
                        .build();

                workoutExerciseRepository.save(workoutExercise);
            }

            return savedWorkout;
        }



    @Override
    public WorkoutPlan getWorkoutById(Long id) {

        return workoutPlanRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Workout not found"));

    }

    @Override
    public List<WorkoutPlan> getAllWorkouts() {

        return workoutPlanRepository.findAll();

    }

    @Override
    public List<WorkoutPlan> getUserWorkouts(Long userId) {

        return workoutPlanRepository.findByUserId(userId);

    }

    @Override
    public WorkoutPlan updateWorkout(Long id, WorkoutPlan workoutPlan) {

        WorkoutPlan existingWorkout = workoutPlanRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Workout not found"));

        existingWorkout.setName(workoutPlan.getName());
        existingWorkout.setDescription(workoutPlan.getDescription());
        existingWorkout.setEstimatedDuration(workoutPlan.getEstimatedDuration());
        existingWorkout.setEstimatedCalories(workoutPlan.getEstimatedCalories());

        return workoutPlanRepository.save(existingWorkout);

    }

    @Override
    public void deleteWorkout(Long id) {

        WorkoutPlan workoutPlan = workoutPlanRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Workout not found"));

        workoutPlanRepository.delete(workoutPlan);

    }
}