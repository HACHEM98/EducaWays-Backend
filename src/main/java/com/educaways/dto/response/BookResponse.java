package com.educaways.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private String description;
    private String coverImageUrl;
    private Integer totalPages;
    private Set<String> genres;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

