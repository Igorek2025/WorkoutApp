package ru.igorek.diplom.Workout.app.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.igorek.diplom.Workout.app.dto.WorkoutRequest;
import ru.igorek.diplom.Workout.app.entity.ExercisesDb;
import ru.igorek.diplom.Workout.app.entity.WorkoutDb;
import ru.igorek.diplom.Workout.app.models.Person;
import ru.igorek.diplom.Workout.app.repositories.ExercisesRepository;
import ru.igorek.diplom.Workout.app.repositories.WorkoutsRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkoutService {
    private WorkoutsRepository workoutsRepository;
    private ExercisesRepository exercisesRepository;

    @Autowired
    public WorkoutService(WorkoutsRepository workoutsRepository, ExercisesRepository exercisesRepository) {
        this.workoutsRepository = workoutsRepository;
        this.exercisesRepository = exercisesRepository;
    }

    public List<WorkoutDb> findAllByOwner(Person owner){
        return workoutsRepository.findByOwner(owner);
    }

    @Transactional
    public void createWorkout(WorkoutRequest request, Person owner){
        List<ExercisesDb> exercises = exercisesRepository.findAllById(request.getExerciseIds());
        WorkoutDb workoutDb = new WorkoutDb();
        workoutDb.setName(request.getName());
        workoutDb.setWorkoutDate(request.getWorkoutDate());
        workoutDb.setOwner(owner);
        workoutDb.setExercises(exercises);
        workoutsRepository.save(workoutDb);
    }

}
