package com.educaways.repository;

import com.educaways.model.ReadingSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReadingSessionRepository extends JpaRepository<ReadingSession, Long> {
    
    Page<ReadingSession> findByUserIdOrderBySessionDateDesc(Long userId, Pageable pageable);
    
    List<ReadingSession> findByUserIdAndSessionDateBetween(Long userId, LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT SUM(rs.pagesRead) FROM ReadingSession rs WHERE rs.user.id = :userId")
    Optional<Integer> getTotalPagesReadByUserId(@Param("userId") Long userId);
    
    @Query("SELECT SUM(rs.minutesRead) FROM ReadingSession rs WHERE rs.user.id = :userId")
    Optional<Integer> getTotalMinutesReadByUserId(@Param("userId") Long userId);
    
    @Query("SELECT rs FROM ReadingSession rs WHERE rs.user.id = :userId AND rs.sessionDate = :date")
    List<ReadingSession> findByUserIdAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
    
    @Query("SELECT rs FROM ReadingSession rs WHERE rs.user.id = :userId AND rs.book.id = :bookId ORDER BY rs.sessionDate DESC")
    List<ReadingSession> findByUserIdAndBookId(@Param("userId") Long userId, @Param("bookId") Long bookId);
}

