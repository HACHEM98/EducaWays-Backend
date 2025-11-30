package com.educaways.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateReadingSessionRequest {
    
    @NotNull(message = "Book ID is required")
    private Long bookId;
    
    @NotNull(message = "Session date is required")
    private LocalDate sessionDate;
    
    @NotNull(message = "Pages read is required")
    @Positive(message = "Pages read must be positive")
    private Integer pagesRead;
    
    @NotNull(message = "Minutes read is required")
    @Positive(message = "Minutes read must be positive")
    private Integer minutesRead;
    
    private String notes;
}

