package org.example.algorithms.searching;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SearchesTest {
    @Test
    void linearReturnsFirstMatchingIndexInOriginalOrder() {
        int[] values = {9, 3, -5, 3, 8};
        assertEquals(0, Searches.linear(values, 9));
        assertEquals(4, Searches.linear(values, 8));
        assertEquals(1, Searches.linear(values, 3));
        assertEquals(-1, Searches.linear(values, 2));
        assertEquals(-1, Searches.linear(new int[0], 9));
    }

    @Test
    void binaryFindsLeftmostMatchInAscendingInput() {
        int[] values = {Integer.MIN_VALUE, -5, -5, 1, Integer.MAX_VALUE};
        assertEquals(0, Searches.binary(values, Integer.MIN_VALUE));
        assertEquals(4, Searches.binary(values, Integer.MAX_VALUE));
        assertEquals(1, Searches.binary(values, -5));
        assertEquals(-1, Searches.binary(values, 0));
        assertEquals(-1, Searches.binary(new int[]{5}, 7));
        assertEquals(-1, Searches.binary(new int[]{5}, 2));
        assertEquals(-1, Searches.binary(new int[0], 9));
    }
}
