package Module3;

import org.example.core.Console;
import org.example.core.Dataset;

/** Compatibility entry point for running all benchmark distributions directly. */
public final class PerformanceAnalyzer {
    private PerformanceAnalyzer() {}

    public static void main(String[] args) {
        Console.launch(System.in, System.out,
                console -> org.example.module3.PerformanceAnalyzer.benchmark(console, Dataset.values()));
    }
}
