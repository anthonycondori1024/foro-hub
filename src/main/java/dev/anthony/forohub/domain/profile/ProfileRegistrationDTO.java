package dev.anthony.forohub.domain.profile;

import jakarta.validation.constraints.NotBlank;

public record ProfileRegistrationDTO(
        @NotBlank
        String name
) {
}