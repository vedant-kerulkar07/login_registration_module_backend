
package com.registrationandlogin.controller;

import java.time.Duration;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.registrationandlogin.dto.AuthResponse;
import com.registrationandlogin.dto.LoginRequest;
import com.registrationandlogin.dto.RegisterRequest;
import com.registrationandlogin.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Value("${jwt.expiration}")
    private long jwtExpiration;

    @Value("${app.cookie.secure:false}")
    private boolean cookieSecure;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Generate and return the CSRF token
    @GetMapping("/csrf")
    public Map<String, String> getCsrfToken(CsrfToken csrfToken) {
        return Map.of("token", csrfToken.getToken());
    }

    // Register a new user
    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody RegisterRequest request) {

        authService.register(request);

        return ResponseEntity.ok("Registration successful");
    }

    // Login user and store JWT in HttpOnly cookie
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = authService.login(request);

        ResponseCookie jwtCookie = ResponseCookie.from(
                    "access_token",
                    response.token()
                )
                .httpOnly(true)
                .secure(cookieSecure)
                .path("/")
                .maxAge(Duration.ofMillis(jwtExpiration))
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, jwtCookie.toString())
                .body(Map.of(
                    "message", response.message(),
                    "name", response.name(),
                    "email", response.email()
                ));
    }

    // Logout user and clear JWT cookie
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout() {

        ResponseCookie clearCookie = ResponseCookie.from(
                    "access_token",
                    ""
                )
                .httpOnly(true)
                .secure(cookieSecure)
                .path("/")
                .maxAge(Duration.ZERO)
                .sameSite("Lax")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, clearCookie.toString())
                .body(Map.of("message", "Logout successful"));
    }
}
