package com.educaways.dto.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class UpdateBookRequest {
    
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;
    
    @Size(max = 100, message = "Author must not exceed 100 characters")
    private String author;
    
    private String description;
    
    private String coverImageUrl;
    
    @Positive(message = "Total pages must be positive")
    private Integer totalPages;
    
    private Set<String> genres;
}

