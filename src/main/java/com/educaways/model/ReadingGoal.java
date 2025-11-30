package com.educaways.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "reading_goals")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReadingGoal {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoalType goalType;
    
    @Column(nullable = false)
    private Integer targetValue; // pages or minutes
    
    @Column(nullable = false)
    private Integer currentValue;
    
    @Column(nullable = false)
    private LocalDate startDate;
    
    @Column(nullable = false)
    private LocalDate endDate;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean isActive = true;
    
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    public enum GoalType {
        DAILY_PAGES,
        DAILY_MINUTES,
        WEEKLY_PAGES,
        WEEKLY_MINUTES
    }
}

