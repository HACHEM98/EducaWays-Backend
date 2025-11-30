package com.educaways.controller;

import com.educaways.dto.request.CreateReadingGoalRequest;
import com.educaways.dto.request.CreateReadingSessionRequest;
import com.educaways.dto.response.*;
import com.educaways.service.ProgressService;
import com.educaways.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/progress")
@RequiredArgsConstructor
@Tag(name = "Progress", description = "Reading progress tracking endpoints")
@SecurityRequirement(name = "bearerAuth")
public class ProgressController {
    
    private final ProgressService progressService;
    private final UserService userService;
    
    @PostMapping("/sessions")
    @Operation(summary = "Create a reading session")
    public ResponseEntity<ReadingSessionResponse> createReadingSession(
            @Valid @RequestBody CreateReadingSessionRequest request,
            Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(progressService.createReadingSession(userId, request));
    }
    
    @GetMapping("/sessions")
    @Operation(summary = "Get user's reading sessions")
    public ResponseEntity<PageResponse<ReadingSessionResponse>> getReadingSessions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.ok(progressService.getUserReadingSessions(userId, page, size));
    }
    
    @GetMapping("/summary")
    @Operation(summary = "Get user's progress summary")
    public ResponseEntity<ProgressSummaryResponse> getProgressSummary(Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.ok(progressService.getProgressSummary(userId));
    }
    
    @GetMapping("/streak")
    @Operation(summary = "Get user's reading streak")
    public ResponseEntity<ReadingStreakResponse> getReadingStreak(Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.ok(progressService.getReadingStreak(userId));
    }
    
    @GetMapping("/books")
    @Operation(summary = "Get user's book progress")
    public ResponseEntity<PageResponse<UserBookProgressResponse>> getUserBookProgress(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.ok(progressService.getUserBookProgress(userId, page, size));
    }
    
    @PostMapping("/goals")
    @Operation(summary = "Create a reading goal")
    public ResponseEntity<ReadingGoalResponse> createReadingGoal(
            @Valid @RequestBody CreateReadingGoalRequest request,
            Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(progressService.createReadingGoal(userId, request));
    }
    
    @GetMapping("/goals")
    @Operation(summary = "Get user's reading goals")
    public ResponseEntity<List<ReadingGoalResponse>> getReadingGoals(Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.ok(progressService.getUserReadingGoals(userId));
    }
    
    @GetMapping("/achievements")
    @Operation(summary = "Get user's achievements")
    public ResponseEntity<List<AchievementResponse>> getAchievements(Authentication authentication) {
        String email = authentication.getName();
        Long userId = userService.getUserByEmail(email).getId();
        return ResponseEntity.ok(progressService.getUserAchievements(userId));
    }
}

