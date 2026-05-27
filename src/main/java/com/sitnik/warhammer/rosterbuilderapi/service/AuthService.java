package com.sitnik.warhammer.rosterbuilderapi.service;

import com.sitnik.warhammer.rosterbuilderapi.dto.auth.AuthResponse;
import com.sitnik.warhammer.rosterbuilderapi.dto.auth.LoginRequest;
import com.sitnik.warhammer.rosterbuilderapi.dto.auth.RegisterRequest;
import com.sitnik.warhammer.rosterbuilderapi.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public AuthResponse register(@Valid RegisterRequest request) {
        return null;
    }

    public AuthResponse login(@Valid LoginRequest request) {
        return null;
    }



}
