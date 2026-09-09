package org.example.core;

import java.util.Random;

public enum Dataset {
    RANDOM("Random"),
    SORTED("Sorted"),
    REVERSE("Reverse-sorted"),
    DUPLICATES("Duplicate-heavy");

    private final String label;

    Dataset(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public int[] generate(int size, Random random) {
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = switch (this) {
                case RANDOM -> random.nextInt(-10_000, 10_001);
                case SORTED -> i;
                case REVERSE -> size - i - 1;
                case DUPLICATES -> random.nextInt(-3, 4);
            };
        }
        return values;
    }
}
