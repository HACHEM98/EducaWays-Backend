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
public class UserBookProgressResponse {
    private Long id;
    private Long userId;
    private Long bookId;
    private String bookTitle;
    private String bookAuthor;
    private String bookCoverImageUrl;
    private Integer pagesRead;
    private Integer minutesRead;
    private Double progressPercentage;
    private Boolean isCompleted;
    private LocalDate startedDate;
    private LocalDate completedDate;
    private LocalDateTime lastReadDate;
}

