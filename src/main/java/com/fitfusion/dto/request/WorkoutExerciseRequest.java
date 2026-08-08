package com.fitfusion.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WorkoutExerciseRequest {

    @NotNull(message = "Exercise ID is required")
    private Long exerciseId;

    @NotNull(message = "Sets are required")
    @Min(value = 1, message = "Sets must be at least 1")
    private Integer sets;

    @NotNull(message = "Reps are required")
    @Min(value = 1, message = "Reps must be at least 1")
    private Integer reps;

    @NotNull(message = "Rest time is required")
    @Min(value = 0, message = "Rest time cannot be negative")
    private Integer restSeconds;

    @NotNull(message = "Exercise order is required")
    @Min(value = 1, message = "Exercise order must start from 1")
    private Integer exerciseOrder;
}