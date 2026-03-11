package dev.anthony.forohub.domain.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CourseRegistrationDTO(
        @NotBlank
        String name,

        @NotNull
        Category category
) {
}