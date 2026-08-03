package com.sitnik.warhammer.rosterbuilderapi.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PointsLimitTest {

    @Test
    void shouldReturnCorrectValues() {
        assertEquals(500, PointsLimit.COMBAT_PATROL.getValue());
        assertEquals(1000, PointsLimit.INCURSION.getValue());
        assertEquals(2000, PointsLimit.STRIKE_FORCE.getValue());
        assertEquals(3000, PointsLimit.ONSLAUGHT.getValue());
        assertEquals(-1, PointsLimit.CUSTOM.getValue());
    }
}