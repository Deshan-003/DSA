package org.example.core;

import java.util.Arrays;
import java.util.List;

public final class Display {
    private static final int PREVIEW_SIZE = 40;

    private Display() {}

    public static String array(int[] values) {
        if (values.length <= PREVIEW_SIZE) {
            return Arrays.toString(values);
        }
        return preview(Arrays.toString(Arrays.copyOf(values, PREVIEW_SIZE)), values.length);
    }

    public static String list(List<?> values) {
        if (values.size() <= PREVIEW_SIZE) {
            return values.toString();
        }
        return preview(values.subList(0, PREVIEW_SIZE).toString(), values.size());
    }

    private static String preview(String firstValues, int size) {
        return firstValues + " ... (showing first " + PREVIEW_SIZE + " of " + size + ")";
    }
}
