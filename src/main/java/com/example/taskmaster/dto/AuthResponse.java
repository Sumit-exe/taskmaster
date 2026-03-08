package com.example.taskmaster.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AuthResponse {

    private Long id;
    private String name;
    private String email;
    private String token;
    private String role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
