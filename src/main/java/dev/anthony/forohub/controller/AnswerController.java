package dev.anthony.forohub.controller;

import dev.anthony.forohub.domain.answer.*;
import dev.anthony.forohub.domain.topic.TopicRepository;
import dev.anthony.forohub.domain.user.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/answers")
public class AnswerController {

    private final AnswerRepository answerRepository;
    private final TopicRepository topicRepository;
    private final UserRepository userRepository;

    public AnswerController(AnswerRepository answerRepository, TopicRepository topicRepository, UserRepository userRepository) {
        this.answerRepository = answerRepository;
        this.topicRepository = topicRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<AnswerDetailDTO> register(@RequestBody @Valid AnswerRegistrationDTO data) {
        var topic = topicRepository.findById(data.topicId())
                .orElseThrow(() -> new EntityNotFoundException("Topic not found"));

        var author = userRepository.findById(data.authorId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        var answer = new Answer(data.message(), topic, author);
        answerRepository.save(answer);

        return ResponseEntity.ok(new AnswerDetailDTO(answer));
    }

    @GetMapping
    public ResponseEntity<Page<AnswerDetailDTO>> list(@PageableDefault(size = 10) Pageable pagination) {
        return ResponseEntity.ok(answerRepository.findAll(pagination).map(AnswerDetailDTO::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnswerDetailDTO> getDetail(@PathVariable Long id) {
        var answer = answerRepository.getReferenceById(id);
        return ResponseEntity.ok(new AnswerDetailDTO(answer));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<AnswerDetailDTO> update(@PathVariable Long id, @RequestBody @Valid AnswerUpdateDTO data) {
        var answer = answerRepository.getReferenceById(id);
        answer.updateMessage(data.message());
        return ResponseEntity.ok(new AnswerDetailDTO(answer));
    }

    @PutMapping("/{id}/solution")
    @Transactional
    public ResponseEntity<AnswerDetailDTO> markAsSolution(@PathVariable Long id, Principal principal) {
        var answer = answerRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        var topic = answer.getTopic();
        String topicAuthorUsername = topic.getAuthor().getUsername();
        String authenticatedUsername = principal.getName();

        if (!topicAuthorUsername.equals(authenticatedUsername)) {
            throw new ValidationException("Only the topic author can mark an answer as a solution");
        }

        answer.markAsSolution();
        topic.markAsSolved();

        return ResponseEntity.ok(new AnswerDetailDTO(answer));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        var answer = answerRepository.getReferenceById(id);
        answerRepository.delete(answer);
        return ResponseEntity.noContent().build();
    }
}