package dev.anthony.forohub.controller;

import dev.anthony.forohub.domain.profile.Profile;
import dev.anthony.forohub.domain.profile.ProfileRepository;
import dev.anthony.forohub.domain.user.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;
    private final ProfileRepository profileRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserController(UserRepository repository, ProfileRepository profileRepository, BCryptPasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.profileRepository = profileRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<UserDetailDTO> register(@RequestBody @Valid UserRegistrationDTO data, UriComponentsBuilder uriBuilder) {

        String encryptedPassword = passwordEncoder.encode(data.password());

        Profile defaultProfile = profileRepository.findByName("ROLE_USER");

        List<Profile> profiles = new ArrayList<>();
        if (defaultProfile != null) {
            profiles.add(defaultProfile);
        }

        User user = new User(data, encryptedPassword, profiles);
        repository.save(user);

        java.net.URI uri = uriBuilder.path("/users/{id}").buildAndExpand(user.getId()).toUri();
        return ResponseEntity.created(uri).body(new UserDetailDTO(user));
    }

    @GetMapping
    public ResponseEntity<Page<UserListDTO>> list(@PageableDefault(size = 10) Pageable pagination) {
        return ResponseEntity.ok(repository.findAll(pagination).map(UserListDTO::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDetailDTO> getDetail(@PathVariable Long id) {
        var user = repository.getReferenceById(id);
        return ResponseEntity.ok(new UserDetailDTO(user));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        var user = repository.getReferenceById(id);
        repository.delete(user);
        return ResponseEntity.noContent().build();
    }
}
