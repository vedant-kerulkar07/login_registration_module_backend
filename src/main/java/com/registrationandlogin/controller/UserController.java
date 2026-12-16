package com.registrationandlogin.controller;

import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/profile")
    public Map<String, String> getProfile(
            Authentication authentication) {

        return Map.of(
            "message", "Welcome! You are authenticated.",
            "email", authentication.getName()
        );
    }
}