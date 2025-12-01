package com.example.framework.utils;

/**
 * Simple logging utility for test framework.
 * Provides basic console logging functionality.
 */
public final class LoggerUtil {

    private LoggerUtil() {
    }

    /**
     * Logs an info message to console.
     *
     * @param msg the message to log
     */
    public static void info(String msg) {
        System.out.println("[INFO] " + msg);
    }

    /**
     * Logs an error message to console.
     *
     * @param msg the error message to log
     */
    public static void error(String msg) {
        System.err.println("[ERROR] " + msg);
    }

    /**
     * Logs a debug message to console.
     *
     * @param msg the debug message to log
     */
    public static void debug(String msg) {
        System.out.println("[DEBUG] " + msg);
    }

    /**
     * Logs a warning message to console.
     *
     * @param msg the warning message to log
     */
    public static void warn(String msg) {
        System.out.println("[WARN] " + msg);
    }
}

