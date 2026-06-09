package com.example.todo.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TodoValidatorTest {

    @Test
    void rejectsNullAndBlankTitles() {
        assertFalse(TodoValidator.isValidTitle(null));
        assertFalse(TodoValidator.isValidTitle(""));
        assertFalse(TodoValidator.isValidTitle("   "));
    }

    @Test
    void acceptsTitlesWithTextAfterTrimming() {
        assertTrue(TodoValidator.isValidTitle("Buy milk"));
        assertTrue(TodoValidator.isValidTitle("  Finish JDBC exercise  "));
    }
}
