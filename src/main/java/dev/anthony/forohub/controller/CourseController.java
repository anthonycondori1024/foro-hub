package dev.anthony.forohub.controller;

import dev.anthony.forohub.domain.course.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseRepository repository;

    public CourseController(CourseRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<CourseDetailDTO> register(@RequestBody @Valid CourseRegistrationDTO data, UriComponentsBuilder uriBuilder) {
        Course course = new Course(data.name(), data.category());
        repository.save(course);

        URI uri = uriBuilder.path("/courses/{id}").buildAndExpand(course.getId()).toUri();
        return ResponseEntity.created(uri).body(new CourseDetailDTO(course));
    }

    @GetMapping
    public ResponseEntity<Page<CourseDetailDTO>> list(@PageableDefault(size = 10) Pageable pagination) {
        var page = repository.findAllByActiveTrue(pagination).map(CourseDetailDTO::new);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    @Transactional
    public ResponseEntity<CourseDetailDTO> update(@RequestBody @Valid CourseUpdateDTO data) {
        Course course = repository.getReferenceById(data.id());
        course.updateInformation(data);

        return ResponseEntity.ok(new CourseDetailDTO(course));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Course course = repository.getReferenceById(id);
        course.deactivate(); // Logic/Soft delete
        return ResponseEntity.noContent().build();
    }
}