package com.example.workoutlog;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
class WorkoutControllerTest {

    @Test
    void rejectsZeroDuration() throws Exception {
        WorkoutRepository repository = mock(WorkoutRepository.class);
        MockMvc mvc = MockMvcBuilders
                .standaloneSetup(new WorkoutController(repository))
                .build();

        mvc.perform(post("/workouts")
                        .contentType("application/json")
                        .content("{\"sport\":\"Running\",\"durationMinutes\":0,\"date\":\"2026-12-13\"}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(repository);
    }
    @Test
    void rejectsReversedDateRange() throws Exception {
        WorkoutRepository repository = mock(WorkoutRepository.class);
        MockMvc mvc = MockMvcBuilders
                .standaloneSetup(new WorkoutController(repository))
                .build();

        mvc.perform(get("/workouts")
                        .param("from", "2026-12-14")
                        .param("to", "2026-12-13"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(repository);
    }
    @Test
    void createsWorkoutWithValidInput() throws Exception {
        WorkoutRepository repository = mock(WorkoutRepository.class);
        when(repository.saveWorkout(any(CreateWorkoutRequest.class))).thenReturn(7L);

        MockMvc mvc = MockMvcBuilders
                .standaloneSetup(new WorkoutController(repository))
                .build();

        mvc.perform(post("/workouts")
                        .contentType("application/json")
                        .content("{\"sport\":\"Running\",\"durationMinutes\":25,\"date\":\"2026-12-13\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(7));
    }
    @Test
    void filtersWorkoutsBySport() throws Exception {
        WorkoutRepository repository = mock(WorkoutRepository.class);
        MockMvc mvc = MockMvcBuilders
                .standaloneSetup(new WorkoutController(repository))
                .build();

        mvc.perform(get("/workouts").param("sport", "Running"))
                .andExpect(status().isOk());

        verify(repository).findByFilters("Running", null, null);
    }
}