package ru.igorek.diplom.Workout.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class WorkoutRequest {
    @NotBlank
    private String name;

    @NotNull
    private LocalDate workoutDate;

    @NotEmpty
    private List<UUID> exerciseIds;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getWorkoutDate() {
        return workoutDate;
    }

    public void setWorkoutDate(LocalDate workoutDate) {
        this.workoutDate = workoutDate;
    }

    public List<UUID> getExerciseIds() {
        return exerciseIds;
    }

    public void setExerciseIds(List<UUID> exerciseIds) {
        this.exerciseIds = exerciseIds;
    }
}
