package com.educaways.repository;

import com.educaways.model.ReadingStreak;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ReadingStreakRepository extends JpaRepository<ReadingStreak, Long> {
    Optional<ReadingStreak> findByUserId(Long userId);
}

