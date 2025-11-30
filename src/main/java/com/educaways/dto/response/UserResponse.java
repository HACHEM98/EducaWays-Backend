package com.educaways.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String email;
    private String name;
    private String avatarUrl;
    private LocalDate dateOfBirth;
    private Integer age;
    private Set<String> interests;
    private String role;
    private LocalDateTime lastLoginDate;
    private LocalDateTime createdAt;
}

