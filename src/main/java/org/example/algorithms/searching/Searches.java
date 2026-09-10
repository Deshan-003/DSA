package org.example.algorithms.searching;

public final class Searches {
    private Searches() {}

    /** Returns the first matching zero-based index, or -1. */
    public static int linear(int[] values, int target) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /** Returns the first matching zero-based index in ascending input, or -1. */
    public static int binary(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length;
        // Find the first value greater than or equal to the target.
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (sorted[middle] < target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low < sorted.length && sorted[low] == target ? low : -1;
    }
}
