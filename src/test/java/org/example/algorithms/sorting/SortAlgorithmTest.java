package org.example.algorithms.sorting;

import org.example.core.Dataset;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SortAlgorithmTest {
    @ParameterizedTest
    @EnumSource(SortAlgorithm.class)
    void matchesReferenceForEdgeCasesAndDistributions(SortAlgorithm algorithm) {
        for (int[] input : new int[][]{
                {}, {42}, {-1, -9, -1, 0, 4},
                {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, Integer.MAX_VALUE}
        }) {
            assertSorts(algorithm, input);
        }
        Random random = new Random(42);
        for (Dataset dataset : Dataset.values()) {
            assertSorts(algorithm, dataset.generate(500, random));
        }
    }

    @ParameterizedTest
    @EnumSource(value = SortAlgorithm.class, names = {"MERGE", "QUICK"})
    void largeMonotoneRandomAndDuplicateInputsFitTheStack(SortAlgorithm algorithm) {
        Random random = new Random(12);
        for (Dataset dataset : Dataset.values()) {
            assertSorts(algorithm, dataset.generate(100_000, random));
        }
        int[] equal = new int[100_000];
        Arrays.fill(equal, -5);
        assertSorts(algorithm, equal);
    }

    private static void assertSorts(SortAlgorithm algorithm, int[] input) {
        int[] expected = input.clone();
        Arrays.sort(expected);
        algorithm.sort(input);
        assertArrayEquals(expected, input, algorithm.label());
    }
}
