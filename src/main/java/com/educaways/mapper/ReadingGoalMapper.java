package com.educaways.mapper;

import com.educaways.dto.response.ReadingGoalResponse;
import com.educaways.model.ReadingGoal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReadingGoalMapper {
    
    @Mapping(target = "userId", source = "user.id")
    ReadingGoalResponse toResponse(ReadingGoal goal);
}

