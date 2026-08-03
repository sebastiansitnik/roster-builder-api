package com.sitnik.warhammer.rosterbuilderapi.entity;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void shouldReturnEmailAsUsername() {
        User user = new User(
                "1",
                "Sebastian",
                "sebastian@example.com",
                "hashedPassword",
                "ROLE_USER"
        );

        assertEquals("sebastian@example.com", user.getUsername());
    }

    @Test
    void shouldReturnHashPasswordAsPassword() {
        User user = new User(
                "1",
                "Sebastian",
                "sebastian@example.com",
                "hashedPassword",
                "ROLE_USER"
        );

        assertEquals("hashedPassword", user.getPassword());
    }

    @Test
    void shouldReturnRoleAsAuthority() {
        User user = new User(
                "1",
                "Sebastian",
                "sebastian@example.com",
                "hashedPassword",
                "ROLE_USER"
        );

        assertEquals(List.of(new SimpleGrantedAuthority("ROLE_USER")), user.getAuthorities());
    }

    @Test
    void shouldReturnAllAccountFlagsTrue() {
        User user = new User(
                "1",
                "Sebastian",
                "sebastian@example.com",
                "hashedPassword",
                "ROLE_USER"
        );

        assertAll(
                () -> assertTrue(user.isAccountNonExpired()),
                () -> assertTrue(user.isAccountNonLocked()),
                () -> assertTrue(user.isCredentialsNonExpired()),
                () -> assertTrue(user.isEnabled())
        );
    }
}