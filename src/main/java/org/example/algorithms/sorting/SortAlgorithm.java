package org.example.algorithms.sorting;

public enum SortAlgorithm {
    BUBBLE("Bubble Sort", "O(n)", "O(n^2)", "O(n^2)", "O(1)"),
    MERGE("Merge Sort", "O(n log n)", "O(n log n)", "O(n log n)", "O(n)"),
    QUICK("Quick Sort", "O(n)", "O(n log n)", "O(n^2)", "O(log n)");

    private final String label;
    private final String best;
    private final String average;
    private final String worst;
    private final String space;

    SortAlgorithm(String label, String best, String average, String worst, String space) {
        this.label = label;
        this.best = best;
        this.average = average;
        this.worst = worst;
        this.space = space;
    }

    public String label() { return label; }
    public String best() { return best; }
    public String average() { return average; }
    public String worst() { return worst; }
    public String space() { return space; }

    public void sort(int[] values) {
        switch (this) {
            case BUBBLE -> bubbleSort(values);
            case MERGE -> mergeSort(values, new int[values.length], 0, values.length);
            case QUICK -> quickSort(values, 0, values.length - 1);
        }
    }

    private static void bubbleSort(int[] values) {
        for (int end = values.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (values[i] > values[i + 1]) {
                    swap(values, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    private static void mergeSort(int[] values, int[] work, int from, int to) {
        if (to - from < 2) {
            return;
        }
        int middle = from + (to - from) / 2;
        mergeSort(values, work, from, middle);
        mergeSort(values, work, middle, to);

        System.arraycopy(values, from, work, from, to - from);
        int left = from;
        int right = middle;
        for (int i = from; i < to; i++) {
            if (right == to || (left < middle && work[left] <= work[right])) {
                values[i] = work[left++];
            } else {
                values[i] = work[right++];
            }
        }
    }

    private static void quickSort(int[] values, int low, int high) {
        while (low < high) {
            int pivot = median(values[low], values[low + (high - low) / 2], values[high]);
            int less = low;
            int greater = high;
            int current = low;
            // Partition into values less than, equal to, and greater than the pivot.
            while (current <= greater) {
                if (values[current] < pivot) {
                    swap(values, less++, current++);
                } else if (values[current] > pivot) {
                    swap(values, current, greater--);
                } else {
                    current++;
                }
            }

            // Recurse on the smaller side and iterate over the larger side to bound stack depth.
            if (less - low < high - greater) {
                quickSort(values, low, less - 1);
                low = greater + 1;
            } else {
                quickSort(values, greater + 1, high);
                high = less - 1;
            }
        }
    }

    private static int median(int a, int b, int c) {
        return Math.max(Math.min(a, b), Math.min(Math.max(a, b), c));
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }
}
