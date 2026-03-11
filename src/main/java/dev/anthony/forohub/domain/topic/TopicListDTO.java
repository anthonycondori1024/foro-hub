package dev.anthony.forohub.domain.topic;

import java.time.LocalDateTime;

public record TopicListDTO(
        Long id,
        String title,
        String message,
        LocalDateTime createdAt,
        TopicStatus status,
        String authorName,
        String courseName
) {
    public TopicListDTO(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCreatedAt(),
                topic.getStatus(),
                topic.getAuthor().getName(),
                topic.getCourse().getName()
        );
    }
}
