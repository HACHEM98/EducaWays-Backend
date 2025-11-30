package com.educaways.dto.request;

import com.educaways.model.ReadingGoal;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateReadingGoalRequest {
    
    @NotNull(message = "Goal type is required")
    private ReadingGoal.GoalType goalType;
    
    @NotNull(message = "Target value is required")
    @Positive(message = "Target value must be positive")
    private Integer targetValue;
    
    @NotNull(message = "Start date is required")
    private LocalDate startDate;
    
    @NotNull(message = "End date is required")
    private LocalDate endDate;
}

