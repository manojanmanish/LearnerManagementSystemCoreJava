package com.airtribe.learntrack.exception;

public final class ExceptionHandler {
    private ExceptionHandler() {
        // Utility class
    }

    public static void handle(Exception exception) {
        String message = exception == null || exception.getMessage() == null
                ? "Unexpected error occurred."
                : exception.getMessage();
        System.out.println("Something went wrong: " + message);
    }
}

