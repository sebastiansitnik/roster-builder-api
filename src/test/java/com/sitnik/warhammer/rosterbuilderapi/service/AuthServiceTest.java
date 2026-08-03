package com.sitnik.warhammer.rosterbuilderapi.service;

import com.sitnik.warhammer.rosterbuilderapi.dto.auth.AuthResponse;
import com.sitnik.warhammer.rosterbuilderapi.dto.auth.LoginRequest;
import com.sitnik.warhammer.rosterbuilderapi.dto.auth.RegisterRequest;
import com.sitnik.warhammer.rosterbuilderapi.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNull;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthService authService;

    @Test
    void shouldReturnNullWhenRegisterIsCalled() {
        RegisterRequest request = new RegisterRequest(
                "A",
                "sebastian@example.com",
                "password123");
        AuthResponse response = authService.register(request);

        assertNull(response);
    }

    @Test
    void shouldReturnNullWhenLoginIsCalled() {
        LoginRequest request = new LoginRequest(
                "sebastian@example.com",
                "password123");
        AuthResponse response = authService.login(request);

        assertNull(response);
    }
}