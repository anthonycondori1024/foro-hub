package dev.anthony.forohub.domain.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicRepository extends JpaRepository<Topic, Long> {

    boolean existsByTitleAndMessage(String title, String message);

    @Query("""
           SELECT t FROM Topic t 
           WHERE t.course.name = :courseName 
           AND YEAR(t.createdAt) = :year
           AND t.active = true
           """)
    Page<Topic> findByCourseAndYear(String courseName, int year, Pageable pagination);

    Page<Topic> findAllByActiveTrue(Pageable pagination);
}
