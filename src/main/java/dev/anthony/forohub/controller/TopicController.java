package dev.anthony.forohub.controller;

import dev.anthony.forohub.domain.course.CourseRepository;
import dev.anthony.forohub.domain.topic.*;
import dev.anthony.forohub.domain.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topics")
public class TopicController {

    private final TopicRepository repository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public TopicController(TopicRepository repository, UserRepository userRepository, CourseRepository courseRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<?> register(@RequestBody @Valid TopicRegistrationDTO data, UriComponentsBuilder uriBuilder) {

        if (repository.existsByTitleAndMessage(data.title(), data.message())) {
            return ResponseEntity.badRequest().body("Error: A topic with the same title and message already exists.");
        }

        var author = userRepository.findByName(data.author());
        var course = courseRepository.findByName(data.course());

        var topic = new Topic(data, author, course);
        repository.save(topic);

        URI uri = uriBuilder.path("/topics/{id}").buildAndExpand(topic.getId()).toUri();
        return ResponseEntity.created(uri).body(new TopicDetailDTO(topic));
    }

    @GetMapping
    public ResponseEntity<Page<TopicListDTO>> list(
            @RequestParam(required = false) String courseName,
            @RequestParam(required = false) Integer year,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.ASC) Pageable pagination) {

        Page<Topic> page;

        if (courseName != null && year != null) {
            page = repository.findByCourseAndYear(courseName, year, pagination);
        } else {
            page = repository.findAllByActiveTrue(pagination);
        }

        return ResponseEntity.ok(page.map(TopicListDTO::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicDetailDTO> getDetail(@PathVariable Long id) {
        return repository.findById(id)
                .map(topic -> ResponseEntity.ok(new TopicDetailDTO(topic)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody @Valid TopicUpdateDTO data) {
        var topic = repository.findById(id)
                .orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Topic not found"));

        // Check for duplicates if content is changing
        if (!topic.getTitle().equals(data.title()) || !topic.getMessage().equals(data.message())) {
            if (repository.existsByTitleAndMessage(data.title(), data.message())) {
                return ResponseEntity.badRequest().body("Error: Another topic with the same title and message already exists.");
            }
        }

        topic.updateInformation(data);
        return ResponseEntity.ok(new TopicDetailDTO(topic));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        var topic = repository.getReferenceById(id);
        topic.deactivate(); // Soft delete

        return ResponseEntity.noContent().build();
    }
}