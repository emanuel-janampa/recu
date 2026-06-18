package com.janampa.ms_auth.dto;

import lombok.Builder;

@Builder
public record UserResponse(
        Long id,
        String username,
        String role) {
}