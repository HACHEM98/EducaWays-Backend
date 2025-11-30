package com.educaways.mapper;

import com.educaways.dto.response.UserBookProgressResponse;
import com.educaways.model.UserBookProgress;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserBookProgressMapper {
    
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "bookTitle", source = "book.title")
    @Mapping(target = "bookAuthor", source = "book.author")
    @Mapping(target = "bookCoverImageUrl", source = "book.coverImageUrl")
    UserBookProgressResponse toResponse(UserBookProgress progress);
}

