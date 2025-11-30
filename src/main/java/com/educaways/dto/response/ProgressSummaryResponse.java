package com.educaways.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProgressSummaryResponse {
    private Integer totalPagesRead;
    private Integer totalMinutesRead;
    private Long totalBooksCompleted;
    private Integer currentStreak;
    private Integer longestStreak;
    private Integer todayPagesRead;
    private Integer todayMinutesRead;
}

