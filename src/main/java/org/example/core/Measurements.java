package org.example.core;

import org.example.algorithms.sorting.SortAlgorithm;

import java.util.Arrays;
import java.util.function.IntSupplier;
import java.util.function.LongSupplier;

public final class Measurements {
    private static final int WARMUPS = 3;
    private static final int TRIALS = 7;

    // Publishing results after timing keeps the work observable to the JVM.
    private static volatile int[] lastSorted;
    private static volatile int lastIndex;

    private Measurements() {}

    public static SortResult sort(SortAlgorithm algorithm, int[] original) {
        int[] values = original.clone();
        long start = System.nanoTime();
        algorithm.sort(values);
        long elapsed = System.nanoTime() - start;
        lastSorted = values;
        return new SortResult(values, elapsed);
    }

    public record SortResult(int[] values, long nanoseconds) {}
    public record Statistics(double average, long median, long minimum) {}
}
