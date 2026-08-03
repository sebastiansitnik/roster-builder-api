package com.sitnik.warhammer.rosterbuilderapi.dto.auth;

public record AuthResponse(
        String token,
        String tokenType,
        String email,
        String role
) {
}
