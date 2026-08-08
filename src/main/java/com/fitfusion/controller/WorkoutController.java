package com.fitfusion.controller;

import com.fitfusion.dto.request.CreateWorkoutRequest;
import com.fitfusion.entity.WorkoutPlan;
import com.fitfusion.service.WorkoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workouts")
@RequiredArgsConstructor
public class WorkoutController {

    private final WorkoutService workoutService;

    @PostMapping
    public ResponseEntity<WorkoutPlan> createWorkout(
            @Valid @RequestBody CreateWorkoutRequest request) {

        WorkoutPlan workout = workoutService.createWorkout(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workout);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkoutPlan> getWorkoutById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                workoutService.getWorkoutById(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<WorkoutPlan>> getAllWorkouts() {

        return ResponseEntity.ok(
                workoutService.getAllWorkouts()
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WorkoutPlan>> getUserWorkouts(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                workoutService.getUserWorkouts(userId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkoutPlan> updateWorkout(
            @PathVariable Long id,
            @RequestBody WorkoutPlan workoutPlan) {

        return ResponseEntity.ok(
                workoutService.updateWorkout(id, workoutPlan)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteWorkout(
            @PathVariable Long id) {

        workoutService.deleteWorkout(id);

        return ResponseEntity.ok("Workout deleted successfully.");
    }

}