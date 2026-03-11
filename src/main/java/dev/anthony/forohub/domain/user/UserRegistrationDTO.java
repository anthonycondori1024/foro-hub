package dev.anthony.forohub.domain.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRegistrationDTO(
        @NotBlank
        String username,

        @NotBlank
        String password,

        @NotBlank
        String name,

        @NotBlank
        @Email
        String email
) {
}
