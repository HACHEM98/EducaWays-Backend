package com.educaways.dto.response;

import com.educaways.model.Achievement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AchievementResponse {
    private Long id;
    private String code;
    private String name;
    private String description;
    private String iconUrl;
    private Achievement.AchievementType type;
    private Integer requiredValue;
    private Boolean unlocked;
    private LocalDateTime unlockedAt;
}

