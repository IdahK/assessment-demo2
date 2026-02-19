package org.example.bankmaskingspringbootstarter.utils;


public class NullChecker {
    /**
     * Checks if a String is null or empty
     * @param value String value to be checked
     * @return boolean value confirming null or empty check
     */
    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
