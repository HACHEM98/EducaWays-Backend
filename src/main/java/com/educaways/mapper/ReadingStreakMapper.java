package com.educaways.mapper;

import com.educaways.dto.response.ReadingStreakResponse;
import com.educaways.model.ReadingStreak;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReadingStreakMapper {
    
    @Mapping(target = "userId", source = "user.id")
    ReadingStreakResponse toResponse(ReadingStreak streak);
}

