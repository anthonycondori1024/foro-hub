package dev.anthony.forohub.domain.topic;

import dev.anthony.forohub.domain.course.Course;
import dev.anthony.forohub.domain.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "topics")
@Entity(name = "Topic")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String message;
    private LocalDateTime createdAt = LocalDateTime.now();
    private Boolean active = true;

    @Enumerated(EnumType.STRING)
    private TopicStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private User author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    public Topic(TopicRegistrationDTO data, User author, Course course) {
        this.title = data.title();
        this.message = data.message();
        this.author = author;
        this.course = course;
        this.createdAt = LocalDateTime.now();
        this.status = TopicStatus.NOT_ANSWERED;
        this.active = true;
    }

    public void updateData(TopicUpdateDTO data) {
        if (data.title() != null) {
            this.title = data.title();
        }
        if (data.message() != null) {
            this.message = data.message();
        }
    }

    public void markAsSolved() {
        this.status = TopicStatus.SOLVED;
    }

    public void deactivate() {
        this.active = false;
    }
}
