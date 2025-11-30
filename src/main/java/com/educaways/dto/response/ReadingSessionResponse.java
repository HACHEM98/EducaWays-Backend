package com.educaways.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReadingSessionResponse {
    private Long id;
    private Long userId;
    private Long bookId;
    private String bookTitle;
    private LocalDate sessionDate;
    private Integer pagesRead;
    private Integer minutesRead;
    private Double progressPercentage;
    private String notes;
    private LocalDateTime createdAt;
}

