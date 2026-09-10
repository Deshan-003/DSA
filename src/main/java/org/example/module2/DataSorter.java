package org.example.module2;

import org.example.algorithms.sorting.SortAlgorithm;
import org.example.core.Console;
import org.example.core.Dataset;
import org.example.core.Display;
import org.example.core.Measurements;

import java.util.Arrays;
import java.util.Random;

public final class DataSorter {
    private static final int MAX_SIZE = 100_000;
    private static final int BUBBLE_LIMIT = 10_000;

    private DataSorter() {}

    public static void run(Console console) {
        int choice = console.menu("Data Sorter", """
                1. Enter integers manually
                2. Generate random integers
                3. Generate sorted integers
                4. Generate reverse-sorted integers
                5. Generate duplicate-heavy integers
                0. Back
                """, 0, 5);
        if (choice == 0) {
            return;
        }

        int size = console.integer("Number of elements (0-100000): ", 0, MAX_SIZE);
        int[] original = choice == 1 ? console.integers(size)
                : Dataset.values()[choice - 2].generate(size, new Random());
        showComparison(console, original);
    }

    private static void showComparison(Console console, int[] original) {
        int[] expected = original.clone();
        Arrays.sort(expected);
        console.out().println("\nOriginal array: " + Display.array(original));
        console.out().println("Each algorithm receives a copy of the same input.");
        console.out().println("Complexities are theoretical. Times are single measurements.");
        console.out().printf("%-13s %12s  %-12s %-12s %-12s %-10s  %s%n",
                "Algorithm", "Time (ns)", "Best", "Average", "Worst", "Space", "Result");

        int[] sorted = null;
        for (SortAlgorithm algorithm : SortAlgorithm.values()) {
            if (algorithm == SortAlgorithm.BUBBLE && original.length > BUBBLE_LIMIT) {
                console.out().printf("%-13s %12s  %-12s %-12s %-12s %-10s  %s%n",
                        algorithm.label(), "-", algorithm.best(), algorithm.average(), algorithm.worst(),
                        algorithm.space(), "Skipped above 10000 elements");
                continue;
            }
            var result = Measurements.sort(algorithm, original);
            boolean correct = Arrays.equals(expected, result.values());
            if (correct) {
                sorted = result.values();
            }
            console.out().printf("%-13s %,12d  %-12s %-12s %-12s %-10s  %s%n",
                    algorithm.label(), result.nanoseconds(), algorithm.best(), algorithm.average(), algorithm.worst(),
                    algorithm.space(), correct ? "Matches ascending order" : "Incorrect: " + Display.array(result.values()));
        }
        if (sorted != null) {
            console.out().println("Sorted array:   " + Display.array(sorted));
        }
        console.out().println("Small JVM timings vary with the machine and run.");
    }
}
