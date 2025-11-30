package com.educaways.mapper;

import com.educaways.dto.response.AchievementResponse;
import com.educaways.model.Achievement;
import com.educaways.model.UserAchievement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AchievementMapper {
    
    AchievementResponse toResponse(Achievement achievement);
    
    @Mapping(target = "id", source = "achievement.id")
    @Mapping(target = "code", source = "achievement.code")
    @Mapping(target = "name", source = "achievement.name")
    @Mapping(target = "description", source = "achievement.description")
    @Mapping(target = "iconUrl", source = "achievement.iconUrl")
    @Mapping(target = "type", source = "achievement.type")
    @Mapping(target = "requiredValue", source = "achievement.requiredValue")
    @Mapping(target = "unlocked", constant = "true")
    @Mapping(target = "unlockedAt", source = "unlockedAt")
    AchievementResponse toResponseWithUnlock(UserAchievement userAchievement);
}

