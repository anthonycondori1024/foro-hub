package dev.anthony.forohub.domain.answer;

import java.time.LocalDateTime;

public record AnswerDetailDTO(
        Long id,
        String message,
        Long topicId,
        Long authorId,
        LocalDateTime createdAt,
        Boolean solution
) {
    public AnswerDetailDTO(Answer answer) {
        this(
                answer.getId(),
                answer.getMessage(),
                answer.getTopic().getId(),
                answer.getAuthor().getId(),
                answer.getCreatedAt(),
                answer.getSolution()
        );
    }
}