package org.example.module3;

import org.example.algorithms.searching.Searches;
import org.example.algorithms.sorting.SortAlgorithm;
import org.example.core.Console;
import org.example.core.Dataset;
import org.example.core.Display;
import org.example.core.Measurements;

import java.util.Arrays;
import java.util.Random;

public final class PerformanceAnalyzer {
    private static final int[] SIZES = {100, 500, 1_000, 5_000, 10_000};
    private static final int SEED = 2300;

    private PerformanceAnalyzer() {}

    public static void run(Console console) {
        while (true) {
            int choice = console.menu("Algorithm Performance Analyzer", """
                    1. Binary search tree demo
                    2. Compare search results on your data
                    0. Back
                    """, 0, 2);
            switch (choice) {
                case 0 -> { return; }
                case 1 -> TreeDemo.run(console);
                case 2 -> compareSearches(console);
                default -> throw new AssertionError("Unreachable menu choice");
            }
        }
    }

    private static void compareSearches(Console console) {
        int size = console.integer("Number of elements (0-100000): ", 0, 100_000);
        int[] original = console.integers(size);
        int key = console.integer("Value to find: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        int[] sorted = original.clone();
        Arrays.sort(sorted);
        console.out().println("Original input: " + Display.array(original));
        console.out().println("Ascending copy: " + Display.array(sorted));
        console.out().println("Linear Search on original input: " + indexLabel(Searches.linear(original, key)));
        console.out().println("Binary Search on ascending copy: " + indexLabel(Searches.binary(sorted, key)));
        console.out().println("Both algorithms return the first matching index in their own input.");
    }

    private static String indexLabel(int index) {
        return index < 0 ? "not found (-1)" : "index " + index + " (zero-based)";
    }
}
