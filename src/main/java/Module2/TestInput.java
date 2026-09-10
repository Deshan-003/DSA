package Module2;

import org.example.core.Console;
import org.example.module2.DataSorter;

/** Compatibility entry point for launching the sorter directly. */
public final class TestInput {
    private TestInput() {}

    public static void main(String[] args) {
        Console.launch(System.in, System.out, DataSorter::run);
    }
}
