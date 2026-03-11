package dev.anthony.forohub.controller;

import dev.anthony.forohub.domain.user.User;
import dev.anthony.forohub.domain.user.UserAuthenticationDTO;
import dev.anthony.forohub.infra.security.JWTTokenDTO;
import dev.anthony.forohub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    // Constructor injection is preferred over @Autowired on fields
    public AuthenticationController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public ResponseEntity<JWTTokenDTO> authenticateUser(@RequestBody @Valid UserAuthenticationDTO authData) {
        Authentication authToken = new UsernamePasswordAuthenticationToken(
                authData.username(),
                authData.password()
        );

        var authenticatedUser = authenticationManager.authenticate(authToken);
        var jwtToken = tokenService.generateToken((User) authenticatedUser.getPrincipal());

        return ResponseEntity.ok(new JWTTokenDTO(jwtToken));
    }
}
