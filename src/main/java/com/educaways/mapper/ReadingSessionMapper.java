package com.educaways.mapper;

import com.educaways.dto.response.ReadingSessionResponse;
import com.educaways.model.ReadingSession;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReadingSessionMapper {
    
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "bookTitle", source = "book.title")
    ReadingSessionResponse toResponse(ReadingSession session);
}

