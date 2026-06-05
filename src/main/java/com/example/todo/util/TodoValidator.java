package com.example.todo.util;

public final class TodoValidator {

    private TodoValidator() {
    }

    public static boolean isValidTitle(String title) {
        return title != null && !title.trim().isEmpty();
    }
}
