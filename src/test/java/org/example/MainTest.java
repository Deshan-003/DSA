package org.example;

import org.example.core.Console;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {
    @Test
    void validatesInputAndNavigatesAcrossAllThreeModulesOnOneStream() {
        String output = run("""
                oops
                99
                1
                5
                11
                11
                5
                9
                City Hall
                Airport
                10
                CITY HALL
                airport
                0
                2
                1
                -1
                4
                3 nope
                3 -2 0 -2
                3
                1
                4
                5 2 5 0
                1
                5
                3
                5
                0 3 7 3 -1
                3
                0
                1
                5
                0
                4
                """);

        assertOrder(output,
                "Enter a whole number from 1 to 4.",
                "The city map is empty.",
                "Locations: 6 | Roads: 6",
                "Fewest-road route: City Hall -> Park -> Market -> Airport (3 roads)",
                "Lowest-weight route: City Hall -> Hospital -> School -> Market -> Airport (total weight 9)",
                "Enter a whole number from 0 to 100000.",
                "Use whole numbers in the 32-bit integer range.",
                "Original array: [3, -2, 0, -2]",
                "Sorted array:   [-2, -2, 0, 3]",
                "Unique nodes: 3 | Height (nodes): 3",
                "Sorted array: [0, 2, 5]",
                "Value found.",
                "Linear Search on original input: index 1",
                "Binary Search on ascending copy: index 2",
                "Locations: 6 | Roads: 6",
                "Goodbye.");
    }

    @Test
    void eofInModuleExitsGracefully() {
        String output = run("2\n1\n3\n1 2\n");
        assertTrue(output.contains("End of input. Goodbye."));
    }

    @Test
    void emptyAndLargeSorterInputsHaveReadableOutput() {
        String output = run("2\n1\n0\n2\n4\n10001\n4\n");
        assertOrder(output, "Sorted array:   []", "showing first 40 of 10001",
                "Skipped above 10000 elements", "Matches ascending order", "Goodbye.");
    }

    private static String run(String input) {
        var output = new ByteArrayOutputStream();
        Console.launch(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(output, true, StandardCharsets.UTF_8), Main::run);
        return output.toString(StandardCharsets.UTF_8);
    }

    private static void assertOrder(String output, String... expected) {
        int previous = 0;
        for (String line : expected) {
            int index = output.indexOf(line, previous);
            assertTrue(index >= 0, () -> "Missing text: " + line + "\n" + output);
            previous = index + line.length();
        }
    }
}
