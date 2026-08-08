package com.fitfusion.controller;

import com.fitfusion.entity.Exercise;
import com.fitfusion.entity.enums.MuscleGroup;
import com.fitfusion.service.ExerciseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
@RequiredArgsConstructor
public class ExerciseController {

    private final ExerciseService exerciseService;

    @PostMapping
    public ResponseEntity<Exercise> createExercise(@RequestBody Exercise exercise) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(exerciseService.createExercise(exercise));
    }

    @GetMapping
    public ResponseEntity<List<Exercise>> getAllExercises() {
        return ResponseEntity.ok(exerciseService.getAllExercises());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exercise> getExerciseById(@PathVariable Long id) {
        return ResponseEntity.ok(exerciseService.getExerciseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Exercise> updateExercise(
            @PathVariable Long id,
            @RequestBody Exercise exercise) {

        return ResponseEntity.ok(exerciseService.updateExercise(id, exercise));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExercise(@PathVariable Long id) {

        exerciseService.deleteExercise(id);

        return ResponseEntity.ok("Exercise deleted successfully.");
    }

    @GetMapping("/muscle/{muscleGroup}")
    public ResponseEntity<List<Exercise>> getByMuscleGroup(
            @PathVariable MuscleGroup muscleGroup) {

        return ResponseEntity.ok(
                exerciseService.getExercisesByMuscleGroup(muscleGroup));
    }
}