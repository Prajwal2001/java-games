package com.subex.cli.input;

import com.subex.cli.CLIException;

import java.util.Scanner;

public class CommandLineInput {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static <T> T getValue(String inputStr, InputType type) {
        if (inputStr == null) {
            throw new CLIException("Input cannot be null");
        }
        inputStr = inputStr.trim();
        if (inputStr.isEmpty()) {
            throw new CLIException("Input cannot be empty");
        }
        Object value = null;
        try {
            switch (type) {
                case INTEGER:
                    value = Integer.valueOf(inputStr);
                    break;
                case LONG:
                    value = Long.valueOf(inputStr);
                    break;
                case DOUBLE:
                    value = Double.valueOf(inputStr);
                    break;
                case STRING:
                    value = inputStr;
                    break;
            }
        } catch (NumberFormatException e) {
            throw new CLIException("Invalid input for type: " + type, e);
        }
        return (T) value;
    }

    public static Integer getInteger() {
        String inputStr = SCANNER.nextLine();
        return getValue(inputStr, InputType.INTEGER);
    }

    public static Long getLong() {
        String inputStr = SCANNER.nextLine();
        return getValue(inputStr, InputType.LONG);
    }

    public static Double getDouble() {
        String inputStr = SCANNER.nextLine();
        return getValue(inputStr, InputType.DOUBLE);
    }

    public static String getString() {
        String inputStr = SCANNER.nextLine();
        return getValue(inputStr, InputType.STRING);
    }

    public static void closeScanner() {
        SCANNER.close();
    }
}
