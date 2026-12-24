package com.employee.tasktracker;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @Test
    void shouldCreateAndDisplayWorkTask() {

        String input = String.join("\n",
                "1",
                "1",
                "Complete Report",
                "Prepare monthly report",
                "2",
                "5"
        ) + "\n";

        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;

        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));

            System.setOut(new PrintStream(output));

            Main.main(new String[0]);

            String consoleOutput = output.toString(StandardCharsets.UTF_8);

            assertTrue(consoleOutput.contains("WORK"));
            assertTrue(consoleOutput.contains("Complete Report"));

        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
    }
    @Test
    void shouldCreateAndDisplayPersonalTask() {

        String input = String.join("\n",
                "1",
                "2",
                "Buy Groceries",
                "Purchase vegetables",
                "2",
                "5"
        ) + "\n";

        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));
            System.setOut(new PrintStream(output));

            Main.main(new String[0]);

            String consoleOutput =
                    output.toString(StandardCharsets.UTF_8);

            assertTrue(consoleOutput.contains("PERSONAL"));
            assertTrue(consoleOutput.contains("Buy Groceries"));

        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
    }
    @Test
    void shouldCompleteTaskThroughConsole() {

        String input = String.join("\n",
                "1",
                "1",
                "Complete Report",
                "Prepare monthly report",
                "3",
                "1",
                "2",
                "5"
        ) + "\n";

        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));
            System.setOut(new PrintStream(output));

            Main.main(new String[0]);

            String consoleOutput =
                    output.toString(StandardCharsets.UTF_8);

            assertTrue(
                    consoleOutput.contains("Task completed successfully.")
            );

            assertTrue(
                    consoleOutput.contains("Status: COMPLETED")
            );

        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
    }
    @Test
    void shouldDeleteTaskThroughConsole() {

        String input = String.join("\n",
                "1",
                "1",
                "Task One",
                "First task",
                "4",
                "1",
                "2",
                "5"
        ) + "\n";

        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));
            System.setOut(new PrintStream(output));

            Main.main(new String[0]);

            String consoleOutput =
                    output.toString(StandardCharsets.UTF_8);

            assertTrue(
                    consoleOutput.contains("Task deleted successfully.")
            );

            assertTrue(
                    consoleOutput.contains("No tasks available.")
            );

        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
    }
    @Test
    void shouldHandleInvalidMenuInput() {

        String input = "abc\n9\n5\n";

        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(
                    input.getBytes(StandardCharsets.UTF_8)
            ));

            System.setOut(new PrintStream(output));

            Main.main(new String[0]);

            String consoleOutput =
                    output.toString(StandardCharsets.UTF_8);

            assertTrue(consoleOutput.contains(
                    "Invalid input. Enter a valid number."
            ));

            assertTrue(consoleOutput.contains(
                    "Invalid menu option."
            ));

            assertTrue(consoleOutput.contains(
                    "Exiting application."
            ));

        } finally {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
    }
}