package dev.anthony.forohub.domain.answer;

import dev.anthony.forohub.domain.topic.Topic;
import dev.anthony.forohub.domain.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "answers")
@Entity(name = "Answer")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topic_id")
    private Topic topic;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private User author;

    private LocalDateTime createdAt = LocalDateTime.now();
    private Boolean active = true;
    private Boolean solution = false;

    public Answer(String message, Topic topic, User author) {
        this.message = message;
        this.topic = topic;
        this.author = author;
        this.createdAt = LocalDateTime.now();
        this.active = true;
        this.solution = false;
    }

    public void updateMessage(String message) {
        this.message = message;
    }

    public void markAsSolution() {
        this.solution = true;
    }

    public void deactivate() {
        this.active = false;
    }
}
