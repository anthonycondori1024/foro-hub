package dev.anthony.forohub.domain.course;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "courses")
@Entity(name = "Course")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Category category;

    private Boolean active;

    public Course(CourseRegistrationDTO data) {
        this.active = true;
        this.name = data.name();
        this.category = data.category();
    }

    // Overloaded constructor used in some controller logic
    public Course(String name, Category category) {
        this.active = true;
        this.name = name;
        this.category = category;
    }

    public void updateInformation(CourseUpdateDTO data) {
        if (data.name() != null) {
            this.name = data.name();
        }
        if (data.category() != null) {
            this.category = data.category();
        }
    }

    public void deactivate() {
        this.active = false;
    }
}