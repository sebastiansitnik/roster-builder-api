package com.sitnik.warhammer.rosterbuilderapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class RosterBuilderApiApplicationMainTest {

    @Test
    void shouldRunMainMethod() {
        assertDoesNotThrow(() -> RosterBuilderApiApplication.main(new String[]{}));
    }
}