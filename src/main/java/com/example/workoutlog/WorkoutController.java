package com.example.workoutlog;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.time.LocalDate;
@RestController
public class WorkoutController {
    private final Workout w1 = new Workout(1, "BJJ", null, null, 45, LocalDate.of(2027, 1, 5));
    private final WorkoutRepository workoutRepository;

    public WorkoutController(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }
    @GetMapping("/workouts")
    public List<Workout> getWorkouts(
            @RequestParam(name = "sport", required = false) String sport,
            @RequestParam(name = "from", required = false) LocalDate from,
            @RequestParam(name = "to", required = false) LocalDate to
    ) {
        if (from != null && to != null && from.isAfter(to)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "from must be on or before to"
            );
        }

        return workoutRepository.findByFilters(sport, from, to);
    }

    @GetMapping("/workouts/{id}")
    public Workout getWorkoutById(@PathVariable("id") long id) {
        return workoutRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Workout not found"));
    }
    @PostMapping("/workouts")
    @ResponseStatus(HttpStatus.CREATED)
    public Workout createWorkout(@RequestBody CreateWorkoutRequest request){
        validateWorkout(request);
        long id = workoutRepository.saveWorkout(request);
        return new Workout(id, request.getSport(), request.getCoach(), request.getNotes(), request.getDurationMinutes(), request.getDate());
    }
    @PutMapping("/workouts/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateWorkout(
            @PathVariable("id") long id,
            @RequestBody CreateWorkoutRequest request
    ) {
        validateWorkout(request);
        int updated = workoutRepository.updateWorkout(id, request);

        if (updated == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Workout not found");
        }
    }
    @DeleteMapping("/workouts/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWorkout(@PathVariable("id") long id) {
        int deleted = workoutRepository.deleteWorkout(id);

        if (deleted == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Workout not found");
        }
    }
    private void validateWorkout(CreateWorkoutRequest request) {
        if (request.getSport() == null || request.getSport().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sport is required");
        }

        if (request.getDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date is required");
        }

        if (request.getDurationMinutes() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Duration must be greater than zero"
            );
        }

    }



}
