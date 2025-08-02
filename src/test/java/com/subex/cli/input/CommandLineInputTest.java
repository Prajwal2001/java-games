package com.subex.cli.input;

import com.subex.cli.CLIException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandLineInputTest {
    @Test
    void testGetValue_Integer_Valid() {
        Integer result = CommandLineInput.getValue("42", InputType.INTEGER);
        assertEquals(42, result);
    }

    @Test
    void testGetValue_Long_Valid() {
        Long result = CommandLineInput.getValue("1234567890", InputType.LONG);
        assertEquals(1234567890L, result);
    }

    @Test
    void testGetValue_Double_Valid() {
        Double result = CommandLineInput.getValue("3.14", InputType.DOUBLE);
        assertEquals(3.14, result);
    }

    @Test
    void testGetValue_String_Valid() {
        String result = CommandLineInput.getValue("hello", InputType.STRING);
        assertEquals("hello", result);
    }

    @Test
    void testGetValue_NullInput() {
        CLIException exception = assertThrows(CLIException.class, () ->
                CommandLineInput.getValue(null, InputType.STRING));
        assertEquals("Input cannot be null", exception.getMessage());
    }

    @Test
    void testGetValue_EmptyInput() {
        CLIException exception = assertThrows(CLIException.class, () ->
                CommandLineInput.getValue("   ", InputType.STRING));
        assertEquals("Input cannot be empty", exception.getMessage());
    }

    @Test
    void testGetValue_InvalidInteger() {
        CLIException exception = assertThrows(CLIException.class, () ->
                CommandLineInput.getValue("abc", InputType.INTEGER));
        assertTrue(exception.getMessage().contains("Invalid input for type: INTEGER"));
    }

    @Test
    void testGetValue_InvalidLong() {
        CLIException exception = assertThrows(CLIException.class, () ->
                CommandLineInput.getValue("abc", InputType.LONG));
        assertTrue(exception.getMessage().contains("Invalid input for type: LONG"));
    }

    @Test
    void testGetValue_InvalidDouble() {
        CLIException exception = assertThrows(CLIException.class, () ->
                CommandLineInput.getValue("abc", InputType.DOUBLE));
        assertTrue(exception.getMessage().contains("Invalid input for type: DOUBLE"));
    }
}

