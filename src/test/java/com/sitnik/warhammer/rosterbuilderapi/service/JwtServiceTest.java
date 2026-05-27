package com.sitnik.warhammer.rosterbuilderapi.service;

import com.sitnik.warhammer.rosterbuilderapi.entity.User;
import io.jsonwebtoken.ExpiredJwtException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

@WebMvcTest(JwtService.class)
public class JwtServiceTest {

    private JwtService jwtService;
    private User user;
    private User otherUser;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();

        ReflectionTestUtils.setField(
                jwtService,
                "secretKey",
                "VGhpc0lzQVN1cGVyTG9uZ1NlY3JldEtleUZvckpXVEhTMjU2MTIzNDU2Nzg5MDEyMzQ1Ng=="
        );
        ReflectionTestUtils.setField(jwtService, "jwtExpiration", 3600000L);

        user = new User(
                "1",
                "Sebastian",
                "sebastian@example.com",
                "hashedPassword",
                "ROLE_USER"
        );

        otherUser = new User(
                "2",
                "Other User",
                "other@example.com",
                "hashedPassword",
                "ROLE_USER"
        );
    }

    @Test
    void shouldGenerateToken() {
        String token = jwtService.generateToken(user);

        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    void shouldExtractUsernameFromToken() {
        String token = jwtService.generateToken(user);

        String username = jwtService.extractUsername(token);

        assertEquals("sebastian@example.com", username);
    }

    @Test
    void shouldReturnTrueWhenTokenIsValidForMatchingUser() {
        String token = jwtService.generateToken(user);

        boolean isValid = jwtService.isTokenValid(token, user);

        assertTrue(isValid);
    }

    @Test
    void shouldReturnFalseWhenTokenBelongsToDifferentUser() {
        String token = jwtService.generateToken(user);

        boolean isValid = jwtService.isTokenValid(token, otherUser);

        assertFalse(isValid);
    }

    @Test
    void shouldThrowExpiredJwtExceptionWhenTokenIsExpired() throws InterruptedException {
        ReflectionTestUtils.setField(jwtService, "jwtExpiration", 1L);

        String token = jwtService.generateToken(user);

        Thread.sleep(5);

        assertThrows(ExpiredJwtException.class, () -> jwtService.isTokenValid(token, user));
    }
}