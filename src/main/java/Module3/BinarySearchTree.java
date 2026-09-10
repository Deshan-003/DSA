package Module3;

import org.example.core.Console;
import org.example.module3.TreeDemo;

/** Compatibility entry point for launching the integer tree demo directly. */
public final class BinarySearchTree {
    private BinarySearchTree() {}

    public static void main(String[] args) {
        Console.launch(System.in, System.out, TreeDemo::run);
    }
}
