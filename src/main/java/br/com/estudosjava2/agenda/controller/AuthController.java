package br.com.estudosjava2.agenda.controller;

import br.com.estudosjava2.agenda.dto.AuthRequest;
import br.com.estudosjava2.agenda.dto.AuthResponse;
import br.com.estudosjava2.agenda.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    public AuthController(AuthService authService) { 
    	this.authService = authService; 
    	}

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
