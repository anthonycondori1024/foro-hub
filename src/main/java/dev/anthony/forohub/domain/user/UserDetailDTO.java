package dev.anthony.forohub.domain.user;

public record UserDetailDTO(
        Long id,
        String username,
        String name,
        String email
) {
    public UserDetailDTO(User user) {
        this(
                user.getId(),
                user.getUsername(), // Refactored from getLogin()
                user.getName(),
                user.getEmail()
        );
    }
}
