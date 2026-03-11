package dev.anthony.forohub.domain.topic;

import jakarta.validation.constraints.NotBlank;

public record TopicRegistrationDTO(
        @NotBlank
        String title,

        @NotBlank
        String message,

        @NotBlank
        String authorName,

        @NotBlank
        String courseName
) {
}
