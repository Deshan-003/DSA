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

}
