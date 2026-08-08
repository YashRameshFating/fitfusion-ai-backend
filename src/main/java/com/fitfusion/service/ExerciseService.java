package com.fitfusion.service;

import com.fitfusion.entity.Exercise;
import com.fitfusion.entity.enums.MuscleGroup;

import java.util.List;

public interface ExerciseService {

    Exercise createExercise(Exercise exercise);

    Exercise updateExercise(Long id, Exercise exercise);

    void deleteExercise(Long id);

    Exercise getExerciseById(Long id);

    List<Exercise> getAllExercises();

    List<Exercise> getExercisesByMuscleGroup(MuscleGroup muscleGroup);

}