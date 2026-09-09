package org.example.algorithms.sorting;

public enum SortAlgorithm {
    BUBBLE("Bubble Sort", "O(n)", "O(n^2)", "O(n^2)", "O(1)");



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

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }
}
