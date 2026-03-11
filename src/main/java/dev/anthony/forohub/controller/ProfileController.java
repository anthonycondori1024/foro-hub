package dev.anthony.forohub.controller;

import dev.anthony.forohub.domain.profile.Profile;
import dev.anthony.forohub.domain.profile.ProfileRegistrationDTO;
import dev.anthony.forohub.domain.profile.ProfileRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/profiles")
public class ProfileController {

    private final ProfileRepository repository;

    public ProfileController(ProfileRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<ProfileRegistrationDTO> register(@RequestBody @Valid ProfileRegistrationDTO data, UriComponentsBuilder uriBuilder) {
        Profile profile = new Profile(data.name());
        repository.save(profile);

        URI uri = uriBuilder.path("/profiles/{id}").buildAndExpand(profile.getId()).toUri();

        // Using .created() is more REST-compliant for POST operations
        return ResponseEntity.created(uri).body(new ProfileDetailDTO(profile));
    }

    @GetMapping
    public ResponseEntity<List<ProfileDetailDTO>> list() {
        var profiles = repository.findAll()
                .stream()
                .map(ProfileDetailDTO::new)
                .toList();
        return ResponseEntity.ok(profiles);
    }
}