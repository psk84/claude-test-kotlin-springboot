package com.sk;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    @DisplayName("Main method should print welcome message")
    void testMainOutputsWelcomeMessage() {
        // Capture System.out
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        try {
            // Run the main method
            Main.main(new String[]{});

            // Verify output
            String output = outContent.toString();
            assertTrue(output.contains("Hello and welcome!"),
                "Output should contain welcome message");
            assertTrue(output.contains("i = 1"),
                "Output should contain loop output");
            assertTrue(output.contains("i = 5"),
                "Output should contain final loop iteration");
        } finally {
            // Restore System.out
            System.setOut(originalOut);
        }
    }

    @Test
    @DisplayName("Main method should print numbers 1 through 5")
    void testMainPrintsCorrectNumberRange() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        try {
            Main.main(new String[]{});

            String output = outContent.toString();
            for (int i = 1; i <= 5; i++) {
                assertTrue(output.contains("i = " + i),
                    "Output should contain i = " + i);
            }
            assertFalse(output.contains("i = 6"),
                "Output should not contain i = 6");
        } finally {
            System.setOut(originalOut);
        }
    }
}
