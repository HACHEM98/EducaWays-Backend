package com.educaways.repository;

import com.educaways.model.UserBookProgress;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserBookProgressRepository extends JpaRepository<UserBookProgress, Long> {
    
    Optional<UserBookProgress> findByUserIdAndBookId(Long userId, Long bookId);
    
    Page<UserBookProgress> findByUserIdOrderByLastReadDateDesc(Long userId, Pageable pageable);
    
    List<UserBookProgress> findByUserIdAndIsCompletedTrue(Long userId);
    
    @Query("SELECT COUNT(ubp) FROM UserBookProgress ubp WHERE ubp.user.id = :userId AND ubp.isCompleted = true")
    Long countCompletedBooksByUserId(@Param("userId") Long userId);
}

