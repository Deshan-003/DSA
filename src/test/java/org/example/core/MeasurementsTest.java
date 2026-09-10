package org.example.core;

import org.example.algorithms.sorting.SortAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class MeasurementsTest {
    @Test
    void sortingReturnsValuesWithoutMutatingInput() {
        int[] original = {5, -2, 0};
        var result = Measurements.sort(SortAlgorithm.QUICK, original);
        assertArrayEquals(new int[]{5, -2, 0}, original);
        assertArrayEquals(new int[]{-2, 0, 5}, result.values());
        assertTrue(result.nanoseconds() >= 0);
    }

    @Test
    void benchmarkExecutesWarmupsAndTrialsAndReportsOrderedStatistics() {
        var calls = new AtomicInteger();
        var stats = Measurements.benchmarkSearch(calls::incrementAndGet);
        assertEquals(10, calls.get());
        assertTrue(stats.minimum() >= 0);
        assertTrue(stats.median() >= stats.minimum());
        assertTrue(stats.average() >= stats.minimum());
    }
}
