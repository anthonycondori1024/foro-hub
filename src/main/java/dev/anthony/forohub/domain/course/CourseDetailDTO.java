package dev.anthony.forohub.domain.course;

public record CourseDetailDTO(
        Long id,
        String name,
        Category category,
        Boolean active
) {
    public CourseDetailDTO(Course course) {
        this(course.getId(), course.getName(), course.getCategory(), course.getActive());
    }
}