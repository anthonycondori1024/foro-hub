package dev.anthony.forohub.domain.answer;

import jakarta.validation.constraints.NotBlank;

public record AnswerUpdateDTO(
        @NotBlank
        String message
) {
}
