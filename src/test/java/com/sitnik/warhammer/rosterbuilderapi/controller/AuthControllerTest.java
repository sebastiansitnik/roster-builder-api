package com.sitnik.warhammer.rosterbuilderapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sitnik.warhammer.rosterbuilderapi.dto.auth.AuthResponse;
import com.sitnik.warhammer.rosterbuilderapi.dto.auth.LoginRequest;
import com.sitnik.warhammer.rosterbuilderapi.dto.auth.RegisterRequest;
import com.sitnik.warhammer.rosterbuilderapi.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuthService authService;

    @Test
    void shouldRegisterUserAndReturn201() throws Exception {
        RegisterRequest request = new RegisterRequest(
                "Sebastian",
                "sebastian@example.com",
                "password123"
        );

        AuthResponse response = new AuthResponse(
                "jwt-register-token",
                "Bearer",
                "sebastian@example.com",
                "ROLE_USER"
        );

        given(authService.register(any(RegisterRequest.class))).willReturn(response);

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token").value("jwt-register-token"));

        verify(authService).register(any(RegisterRequest.class));
    }

    @Test
    void shouldLoginUserAndReturn200() throws Exception {
        LoginRequest request = new LoginRequest(
                "sebastian@example.com",
                "password123"
        );

        AuthResponse response = new AuthResponse(
                "jwt-login-token",
                "Bearer",
                "sebastian@example.com",
                "ROLE_USER"
        );

        given(authService.login(any(LoginRequest.class))).willReturn(response);

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("jwt-login-token"));

        verify(authService).login(any(LoginRequest.class));
    }
}