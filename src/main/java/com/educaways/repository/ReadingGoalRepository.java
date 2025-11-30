package com.educaways.repository;

import com.educaways.model.ReadingGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReadingGoalRepository extends JpaRepository<ReadingGoal, Long> {
    
    List<ReadingGoal> findByUserIdAndIsActiveTrue(Long userId);
    
    Optional<ReadingGoal> findByUserIdAndGoalTypeAndIsActiveTrue(Long userId, ReadingGoal.GoalType goalType);
    
    List<ReadingGoal> findByUserIdAndStartDateLessThanEqualAndEndDateGreaterThanEqualAndIsActiveTrue(
            Long userId, LocalDate date1, LocalDate date2);
}

