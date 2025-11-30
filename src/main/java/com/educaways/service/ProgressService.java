package com.educaways.service;

import com.educaways.dto.request.CreateReadingGoalRequest;
import com.educaways.dto.request.CreateReadingSessionRequest;
import com.educaways.dto.response.*;
import com.educaways.exception.BadRequestException;
import com.educaways.exception.ResourceNotFoundException;
import com.educaways.mapper.*;
import com.educaways.model.*;
import com.educaways.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProgressService {
    
    private final ReadingSessionRepository readingSessionRepository;
    private final UserBookProgressRepository userBookProgressRepository;
    private final ReadingGoalRepository readingGoalRepository;
    private final ReadingStreakRepository readingStreakRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final AchievementRepository achievementRepository;
    private final UserAchievementRepository userAchievementRepository;
    private final ReadingSessionMapper readingSessionMapper;
    private final UserBookProgressMapper userBookProgressMapper;
    private final ReadingGoalMapper readingGoalMapper;
    private final ReadingStreakMapper readingStreakMapper;
    private final AchievementMapper achievementMapper;
    
    @Transactional
    public ReadingSessionResponse createReadingSession(Long userId, CreateReadingSessionRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        Book book = bookRepository.findById(request.getBookId())
                .filter(Book::getIsActive)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        
        if (request.getPagesRead() > book.getTotalPages()) {
            throw new BadRequestException("Pages read cannot exceed total pages of the book");
        }
        
        double progressPercentage = (double) request.getPagesRead() / book.getTotalPages() * 100;
        
        ReadingSession session = ReadingSession.builder()
                .user(user)
                .book(book)
                .sessionDate(request.getSessionDate())
                .pagesRead(request.getPagesRead())
                .minutesRead(request.getMinutesRead())
                .progressPercentage(progressPercentage)
                .notes(request.getNotes())
                .build();
        
        session = readingSessionRepository.save(session);
        
        // Update user book progress
        updateUserBookProgress(user, book, request.getPagesRead(), request.getMinutesRead());
        
        // Update reading streak
        updateReadingStreak(user, request.getSessionDate());
        
        // Check for achievements
        checkAndUnlockAchievements(user);
        
        return readingSessionMapper.toResponse(session);
    }
    
    public PageResponse<ReadingSessionResponse> getUserReadingSessions(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<ReadingSession> sessions = readingSessionRepository.findByUserIdOrderBySessionDateDesc(userId, pageable);
        
        List<ReadingSessionResponse> content = sessions.getContent().stream()
                .map(readingSessionMapper::toResponse)
                .collect(Collectors.toList());
        
        return PageResponse.<ReadingSessionResponse>builder()
                .content(content)
                .page(sessions.getNumber())
                .size(sessions.getSize())
                .totalElements(sessions.getTotalElements())
                .totalPages(sessions.getTotalPages())
                .first(sessions.isFirst())
                .last(sessions.isLast())
                .build();
    }
    
    public ProgressSummaryResponse getProgressSummary(Long userId) {
        Integer totalPagesRead = readingSessionRepository.getTotalPagesReadByUserId(userId).orElse(0);
        Integer totalMinutesRead = readingSessionRepository.getTotalMinutesReadByUserId(userId).orElse(0);
        Long totalBooksCompleted = userBookProgressRepository.countCompletedBooksByUserId(userId);
        
        ReadingStreak streak = readingStreakRepository.findByUserId(userId)
                .orElse(ReadingStreak.builder()
                        .currentStreak(0)
                        .longestStreak(0)
                        .build());
        
        LocalDate today = LocalDate.now();
        List<ReadingSession> todaySessions = readingSessionRepository.findByUserIdAndDate(userId, today);
        Integer todayPagesRead = todaySessions.stream()
                .mapToInt(ReadingSession::getPagesRead)
                .sum();
        Integer todayMinutesRead = todaySessions.stream()
                .mapToInt(ReadingSession::getMinutesRead)
                .sum();
        
        return ProgressSummaryResponse.builder()
                .totalPagesRead(totalPagesRead)
                .totalMinutesRead(totalMinutesRead)
                .totalBooksCompleted(totalBooksCompleted)
                .currentStreak(streak.getCurrentStreak())
                .longestStreak(streak.getLongestStreak())
                .todayPagesRead(todayPagesRead)
                .todayMinutesRead(todayMinutesRead)
                .build();
    }
    
    public ReadingStreakResponse getReadingStreak(Long userId) {
        ReadingStreak streak = readingStreakRepository.findByUserId(userId)
                .orElse(ReadingStreak.builder()
                        .user(userRepository.findById(userId)
                                .orElseThrow(() -> new ResourceNotFoundException("User not found")))
                        .currentStreak(0)
                        .longestStreak(0)
                        .lastReadDate(LocalDate.now().minusDays(1))
                        .build());
        
        return readingStreakMapper.toResponse(streak);
    }
    
    public PageResponse<UserBookProgressResponse> getUserBookProgress(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<UserBookProgress> progressPage = userBookProgressRepository.findByUserIdOrderByLastReadDateDesc(userId, pageable);
        
        List<UserBookProgressResponse> content = progressPage.getContent().stream()
                .map(userBookProgressMapper::toResponse)
                .collect(Collectors.toList());
        
        return PageResponse.<UserBookProgressResponse>builder()
                .content(content)
                .page(progressPage.getNumber())
                .size(progressPage.getSize())
                .totalElements(progressPage.getTotalElements())
                .totalPages(progressPage.getTotalPages())
                .first(progressPage.isFirst())
                .last(progressPage.isLast())
                .build();
    }
    
    @Transactional
    public ReadingGoalResponse createReadingGoal(Long userId, CreateReadingGoalRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new BadRequestException("End date must be after start date");
        }
        
        ReadingGoal goal = ReadingGoal.builder()
                .user(user)
                .goalType(request.getGoalType())
                .targetValue(request.getTargetValue())
                .currentValue(0)
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .isActive(true)
                .build();
        
        goal = readingGoalRepository.save(goal);
        return readingGoalMapper.toResponse(goal);
    }
    
    public List<ReadingGoalResponse> getUserReadingGoals(Long userId) {
        List<ReadingGoal> goals = readingGoalRepository.findByUserIdAndIsActiveTrue(userId);
        return goals.stream()
                .map(readingGoalMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    public List<AchievementResponse> getUserAchievements(Long userId) {
        List<UserAchievement> userAchievements = userAchievementRepository.findByUserId(userId);
        List<Achievement> allAchievements = achievementRepository.findAll();
        
        return allAchievements.stream()
                .map(achievement -> {
                    UserAchievement userAchievement = userAchievements.stream()
                            .filter(ua -> ua.getAchievement().getId().equals(achievement.getId()))
                            .findFirst()
                            .orElse(null);
                    
                    if (userAchievement != null) {
                        return achievementMapper.toResponseWithUnlock(userAchievement);
                    } else {
                        AchievementResponse response = achievementMapper.toResponse(achievement);
                        response.setUnlocked(false);
                        response.setUnlockedAt(null);
                        return response;
                    }
                })
                .collect(Collectors.toList());
    }
    
    @Transactional
    private void updateUserBookProgress(User user, Book book, Integer pagesRead, Integer minutesRead) {
        UserBookProgress progress = userBookProgressRepository.findByUserIdAndBookId(user.getId(), book.getId())
                .orElse(UserBookProgress.builder()
                        .user(user)
                        .book(book)
                        .pagesRead(0)
                        .minutesRead(0)
                        .progressPercentage(0.0)
                        .isCompleted(false)
                        .build());
        
        progress.setPagesRead(progress.getPagesRead() + pagesRead);
        progress.setMinutesRead(progress.getMinutesRead() + minutesRead);
        progress.setProgressPercentage((double) progress.getPagesRead() / book.getTotalPages() * 100);
        progress.setLastReadDate(LocalDateTime.now());
        
        if (progress.getProgressPercentage() >= 100.0 && !progress.getIsCompleted()) {
            progress.setIsCompleted(true);
            progress.setCompletedDate(LocalDate.now());
        }
        
        userBookProgressRepository.save(progress);
    }
    
    @Transactional
    private void updateReadingStreak(User user, LocalDate sessionDate) {
        ReadingStreak streak = readingStreakRepository.findByUserId(user.getId())
                .orElse(ReadingStreak.builder()
                        .user(user)
                        .currentStreak(0)
                        .longestStreak(0)
                        .lastReadDate(LocalDate.now().minusDays(2))
                        .build());
        
        LocalDate lastReadDate = streak.getLastReadDate();
        LocalDate yesterday = LocalDate.now().minusDays(1);
        
        if (sessionDate.equals(LocalDate.now()) || sessionDate.equals(yesterday)) {
            if (lastReadDate == null || lastReadDate.isBefore(yesterday)) {
                // Reset streak if more than 1 day gap
                if (lastReadDate != null && lastReadDate.isBefore(yesterday)) {
                    streak.setCurrentStreak(1);
                } else {
                    streak.setCurrentStreak(streak.getCurrentStreak() + 1);
                }
            } else if (lastReadDate.equals(yesterday) || lastReadDate.equals(LocalDate.now())) {
                // Continue streak
                if (!sessionDate.equals(lastReadDate)) {
                    streak.setCurrentStreak(streak.getCurrentStreak() + 1);
                }
            }
            
            if (streak.getCurrentStreak() > streak.getLongestStreak()) {
                streak.setLongestStreak(streak.getCurrentStreak());
            }
            
            streak.setLastReadDate(sessionDate);
            readingStreakRepository.save(streak);
        }
    }
    
    @Transactional
    private void checkAndUnlockAchievements(User user) {
        Integer totalPagesRead = readingSessionRepository.getTotalPagesReadByUserId(user.getId()).orElse(0);
        Integer totalMinutesRead = readingSessionRepository.getTotalMinutesReadByUserId(user.getId()).orElse(0);
        Long booksCompleted = userBookProgressRepository.countCompletedBooksByUserId(user.getId());
        ReadingStreak streak = readingStreakRepository.findByUserId(user.getId())
                .orElse(ReadingStreak.builder().currentStreak(0).build());
        
        List<Achievement> achievements = achievementRepository.findAll();
        
        for (Achievement achievement : achievements) {
            if (userAchievementRepository.findByUserIdAndAchievementId(user.getId(), achievement.getId()).isPresent()) {
                continue; // Already unlocked
            }
            
            boolean shouldUnlock = false;
            
            switch (achievement.getType()) {
                case TOTAL_PAGES:
                    shouldUnlock = totalPagesRead >= achievement.getRequiredValue();
                    break;
                case TOTAL_MINUTES:
                    shouldUnlock = totalMinutesRead >= achievement.getRequiredValue();
                    break;
                case STREAK_DAYS:
                    shouldUnlock = streak.getCurrentStreak() >= achievement.getRequiredValue();
                    break;
                case BOOKS_COMPLETED:
                    shouldUnlock = booksCompleted >= achievement.getRequiredValue();
                    break;
                case DAYS_ACTIVE:
                    // TODO: Implement days active tracking logic
                    shouldUnlock = false;
                    break;
            }
            
            if (shouldUnlock) {
                UserAchievement userAchievement = UserAchievement.builder()
                        .user(user)
                        .achievement(achievement)
                        .build();
                userAchievementRepository.save(userAchievement);
            }
        }
    }
}

