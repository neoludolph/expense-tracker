package de.neoludolph.expense_tracker_api.Controller;

import de.neoludolph.expense_tracker_api.Dto.LoginRequest;
import de.neoludolph.expense_tracker_api.Dto.RegisterRequest;
import de.neoludolph.expense_tracker_api.Service.AuthService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(@Qualifier("standardAuthService") AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest) {
        return "Login empfangen";
    }
}
