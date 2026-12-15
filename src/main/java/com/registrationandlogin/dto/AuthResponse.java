package com.registrationandlogin.dto;

public record AuthResponse(
    String token,
    String message,
    String name,
    String email
) {}
