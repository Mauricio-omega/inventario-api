package inventario_api.controller;

import inventario_api.dto.AuthResponse;
import inventario_api.dto.LoginRequest;
import inventario_api.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final String adminPasswordHash;

    public AuthController(JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.adminPasswordHash = passwordEncoder.encode("admin123");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        if (!"admin".equals(request.username()) || !passwordEncoder.matches(request.password(), adminPasswordHash)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = jwtService.generarToken(request.username());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}