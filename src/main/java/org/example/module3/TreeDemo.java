package org.example.module3;

import org.example.core.Console;
import org.example.core.Display;
import org.example.structures.BinarySearchTree;

import java.util.List;

public final class TreeDemo {
    private TreeDemo() {}

    public static void run(Console console) {
        console.out().println("\n=== Binary Search Tree ===");
        int size = console.integer("Number of values (0-10000): ", 0, 10_000);
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int value : console.integers(size)) {
            tree.insert(value);
        }

        console.out().printf("Unique nodes: %d | Height (nodes): %d%n", tree.size(), tree.height());
        console.out().println("In-order:   " + Display.list(tree.inOrder()));
        console.out().println("Pre-order:  " + Display.list(tree.preOrder()));
        console.out().println("Post-order: " + Display.list(tree.postOrder()));
        console.out().println("Sorted array: " + Display.list(List.of(tree.toArray(Integer[]::new))));
        if (console.integer("Search this tree? 1 = yes, 0 = back: ", 0, 1) == 1) {
            int key = console.integer("Value to find: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
            console.out().println(tree.contains(key) ? "Value found." : "Value not found.");
        }
    }
}
