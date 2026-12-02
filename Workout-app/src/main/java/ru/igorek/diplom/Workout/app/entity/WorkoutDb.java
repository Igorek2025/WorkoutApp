package ru.igorek.diplom.Workout.app.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import ru.igorek.diplom.Workout.app.models.Person;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "workouts")
public class WorkoutDb {

    public WorkoutDb() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotEmpty
    private String name;

    @NotNull
    private LocalDate workoutDate;

    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person owner;

    @ManyToMany
    @JoinTable(name = "workout_exercises", joinColumns = @JoinColumn(name = "workout_id"), inverseJoinColumns = @JoinColumn(name = "exercise_id"))
    private List<ExercisesDb> exercises;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public List<ExercisesDb> getExercises() {
        return exercises;
    }

    public void setExercises(List<ExercisesDb> exercises) {
        this.exercises = exercises;
    }
}
