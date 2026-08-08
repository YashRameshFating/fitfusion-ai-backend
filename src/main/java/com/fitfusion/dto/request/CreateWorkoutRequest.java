package com.fitfusion.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CreateWorkoutRequest {

    @NotBlank(message = "Workout name is required")
    private String name;

    private String description;

    @NotNull(message = "Estimated duration is required")
    @Min(value = 1, message = "Duration must be greater than 0")
    private Integer estimatedDuration;

    @NotNull(message = "Estimated calories are required")
    @Min(value = 1, message = "Calories must be greater than 0")
    private Integer estimatedCalories;

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotEmpty(message = "Workout must contain at least one exercise")
    private List<WorkoutExerciseRequest> exercises;
}