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
                    2. Benchmark sorting and searching
                    3. Compare search results on your data
                    0. Back
                    """, 0, 3);
            switch (choice) {
                case 0 -> { return; }
                case 1 -> TreeDemo.run(console);
                case 2 -> chooseBenchmark(console);
                case 3 -> compareSearches(console);
                default -> throw new AssertionError("Unreachable menu choice");
            }
        }
    }

    private static void chooseBenchmark(Console console) {
        int choice = console.menu("Benchmark distributions", """
                1. Random
                2. Sorted
                3. Reverse-sorted
                4. Duplicate-heavy
                5. All distributions
                0. Back
                """, 0, 5);
        if (choice == 0) {
            return;
        }
        Dataset[] distributions = choice == 5 ? Dataset.values()
                : new Dataset[]{Dataset.values()[choice - 1]};
        benchmark(console, distributions);
    }

    public static void benchmark(Console console, Dataset... distributions) {
        console.out().println("\nBenchmark: 3 warm-up runs and 7 measured runs per row.");
        console.out().println("Times are approximate and depend on the JVM and machine.");
        console.out().println("Searches use the same ascending copy and show a hit and a miss.");
        console.out().println("Dataset generation, input copying and output are outside timing.");
        Random random = new Random(SEED);
        for (Dataset distribution : distributions) {
            console.out().println("\n" + distribution.label() + " input");
            console.out().printf("%7s  %-23s %14s %12s %12s%n",
                    "Size", "Algorithm / case", "Average ns", "Median ns", "Minimum ns");
            for (int size : SIZES) {
                int[] original = distribution.generate(size, random);
                int[] sorted = original.clone();
                Arrays.sort(sorted);
                int hit = sorted[sorted.length - 1];
                int miss = Integer.MAX_VALUE;

                for (SortAlgorithm sort : SortAlgorithm.values()) {
                    printRow(console, size, sort.label(), Measurements.benchmarkSort(sort, original));
                }
                printRow(console, size, "Linear Search / hit",
                        Measurements.benchmarkSearch(() -> Searches.linear(sorted, hit)));
                printRow(console, size, "Binary Search / hit",
                        Measurements.benchmarkSearch(() -> Searches.binary(sorted, hit)));
                printRow(console, size, "Linear Search / miss",
                        Measurements.benchmarkSearch(() -> Searches.linear(sorted, miss)));
                printRow(console, size, "Binary Search / miss",
                        Measurements.benchmarkSearch(() -> Searches.binary(sorted, miss)));
            }
        }
    }

    private static void printRow(Console console, int size, String algorithm, Measurements.Statistics stats) {
        console.out().printf("%,7d  %-23s %,14.1f %,12d %,12d%n",
                size, algorithm, stats.average(), stats.median(), stats.minimum());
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
