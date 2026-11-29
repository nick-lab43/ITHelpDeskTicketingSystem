package com.nicklab43.helpdesk.user;

import java.time.LocalDateTime;

public record UserResponse(Long id, String email, String firstName, String lastName,
                          Role role, boolean enabled, LocalDateTime createdAt,
                          LocalDateTime updatedAt) {
    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getEmail(), user.getFirstName(),
                user.getLastName(), user.getRole(), user.isEnabled(),
                user.getCreatedAt(), user.getUpdatedAt());
    }
}
