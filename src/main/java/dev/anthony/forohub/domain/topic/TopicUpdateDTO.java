package dev.anthony.forohub.domain.topic;

import jakarta.validation.constraints.NotBlank;

public record TopicUpdateDTO(
        @NotBlank
        String title,

        @NotBlank
        String message
) {
}