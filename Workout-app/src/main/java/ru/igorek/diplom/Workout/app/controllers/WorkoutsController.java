package ru.igorek.diplom.Workout.app.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import ru.igorek.diplom.Workout.app.dto.WorkoutRequest;
import ru.igorek.diplom.Workout.app.entity.WorkoutDb;
import ru.igorek.diplom.Workout.app.security.PersonDetails;
import ru.igorek.diplom.Workout.app.services.WorkoutService;

import java.util.List;

@RestController
@RequestMapping("/workouts")
public class WorkoutsController {

    private final WorkoutService workoutService;

    @Autowired
    public WorkoutsController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @GetMapping("/all")
    public List<WorkoutDb> getAllWorkouts(@AuthenticationPrincipal PersonDetails personDetails) {
        return workoutService.findAllByOwner(personDetails.getPerson());
    }

    @PostMapping("/create")
    public ResponseEntity<?> createWorkout(@Valid @RequestBody WorkoutRequest request,
                                           BindingResult bindingResult,
                                           @AuthenticationPrincipal PersonDetails personDetails) {
        if (bindingResult.hasErrors()) {
            StringBuilder errorMsg = new StringBuilder();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errorMsg.append(error.getField())
                        .append(" - ")
                        .append(error.getDefaultMessage())
                        .append("; ");
            }
            return ResponseEntity.badRequest().body(errorMsg.toString());
        }

        workoutService.createWorkout(request, personDetails.getPerson());
        return ResponseEntity.ok(HttpStatus.OK);
    }
}