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

    public static Statistics benchmarkSearch(IntSupplier search) {
        return benchmark(() -> {
            long start = System.nanoTime();
            int index = search.getAsInt();
            long elapsed = System.nanoTime() - start;
            lastIndex = index;
            return elapsed;
        });
    }

    public static Statistics benchmarkSort(SortAlgorithm algorithm, int[] original) {
        return benchmark(() -> sort(algorithm, original).nanoseconds());
    }

    private static Statistics benchmark(LongSupplier operation) {
        for (int i = 0; i < WARMUPS; i++) {
            operation.getAsLong();
        }

        long[] samples = new long[TRIALS];
        double total = 0;
        for (int i = 0; i < samples.length; i++) {
            samples[i] = operation.getAsLong();
            total += samples[i];
        }
        Arrays.sort(samples);
        return new Statistics(total / samples.length, samples[samples.length / 2], samples[0]);
    }

    public record SortResult(int[] values, long nanoseconds) {}
    public record Statistics(double average, long median, long minimum) {}
}
