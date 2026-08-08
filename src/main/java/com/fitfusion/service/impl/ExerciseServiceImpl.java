package com.fitfusion.service.impl;

import com.fitfusion.entity.Exercise;
import com.fitfusion.entity.enums.MuscleGroup;
import com.fitfusion.exception.ResourceNotFoundException;
import com.fitfusion.repository.ExerciseRepository;
import com.fitfusion.service.ExerciseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciseServiceImpl implements ExerciseService {

    private final ExerciseRepository exerciseRepository;

    @Override
    public Exercise createExercise(Exercise exercise) {
        return exerciseRepository.save(exercise);
    }

    @Override
    public Exercise updateExercise(Long id, Exercise exercise) {

        Exercise existing = exerciseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Exercise not found"));

        existing.setName(exercise.getName());
        existing.setDescription(exercise.getDescription());
        existing.setMuscleGroup(exercise.getMuscleGroup());
        existing.setEquipment(exercise.getEquipment());
        existing.setDifficulty(exercise.getDifficulty());
        existing.setCaloriesPerMinute(exercise.getCaloriesPerMinute());
        existing.setInstructions(exercise.getInstructions());

        return exerciseRepository.save(existing);
    }

    @Override
    public void deleteExercise(Long id) {

        Exercise exercise = exerciseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Exercise not found"));

        exerciseRepository.delete(exercise);

    }

    @Override
    public Exercise getExerciseById(Long id) {

        return exerciseRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Exercise not found"));

    }

    @Override
    public List<Exercise> getAllExercises() {
        return exerciseRepository.findAll();
    }

    @Override
    public List<Exercise> getExercisesByMuscleGroup(MuscleGroup muscleGroup) {
        return exerciseRepository.findByMuscleGroup(muscleGroup);
    }
}