package com.procesador.validation;

public class Validaciones {
    public static boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        return str.matches("-?\\d+");
    }

    public static boolean isDecimal(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        return str.matches("-?\\d+(\\.\\d+)?");
    }

    public static boolean isAlphanumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        return str.matches("[a-zA-Z0-9]+");
    }

    public static boolean isBoolean(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        return str.equalsIgnoreCase("true") || str.equalsIgnoreCase("false");
    }

    public static boolean isValidEmail(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }

        return str.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }
}
