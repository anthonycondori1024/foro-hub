package dev.anthony.forohub.domain.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.jspecify.annotations.Nullable;

public record UserAuthenticationDTO(
        @NotBlank
        @Email
        String email,

        @NotBlank
        String password
) {
    public @Nullable Object username() {
        return null;
    }
}