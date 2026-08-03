package com.sitnik.warhammer.rosterbuilderapi.dto.auth;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AuthResponseTest {

    @Test
    void shouldCreateAuthResponseWithAllFields() {
        AuthResponse response = new AuthResponse(
                "jwt-token-123",
                "Bearer",
                "user@example.com",
                "ROLE_USER"
        );

        assertEquals("jwt-token-123", response.token());
        assertEquals("Bearer", response.tokenType());
        assertEquals("user@example.com", response.email());
        assertEquals("ROLE_USER", response.role());
    }

    @Test
    void shouldCreateAuthResponseWithNullFields() {
        AuthResponse response = new AuthResponse(null, null, null, null);

        assertNull(response.token());
        assertNull(response.tokenType());
        assertNull(response.email());
        assertNull(response.role());
    }
}