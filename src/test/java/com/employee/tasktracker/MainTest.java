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
}