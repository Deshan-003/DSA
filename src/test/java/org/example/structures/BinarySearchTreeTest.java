package org.example.structures;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {
    @Test
    void emptyTreeHasZeroHeightAndNoValues() {
        var tree = new BinarySearchTree<Integer>();
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
        assertFalse(tree.contains(0));
        assertFalse(tree.remove(0));
        assertTrue(tree.inOrder().isEmpty());
        assertTrue(tree.preOrder().isEmpty());
        assertTrue(tree.postOrder().isEmpty());
        assertArrayEquals(new Integer[0], tree.toArray(Integer[]::new));
    }

    @Test
    void traversalsAndArrayContainExactlyTheUniqueValues() {
        var tree = tree(4, 2, 7, 1, 3, 6, 9);
        assertFalse(tree.insert(2));
        assertTrue(tree.contains(7));
        assertFalse(tree.contains(10));
        assertEquals(7, tree.size());
        assertEquals(3, tree.height());
        assertEquals(List.of(1, 2, 3, 4, 6, 7, 9), tree.inOrder());
        assertEquals(List.of(4, 2, 1, 3, 7, 6, 9), tree.preOrder());
        assertEquals(List.of(1, 3, 2, 6, 9, 7, 4), tree.postOrder());
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 6, 7, 9}, tree.toArray(Integer[]::new));
    }

    @Test
    void removingLeafSingleChildAndTwoChildNodesKeepsTreeOrdered() {
        var tree = tree(4, 2, 7, 1, 3, 6, 9, 8);
        assertTrue(tree.remove(4));
        assertTrue(tree.remove(9));
        assertTrue(tree.remove(1));
        assertFalse(tree.remove(4));
        assertEquals(List.of(2, 3, 6, 7, 8), tree.inOrder());
        assertEquals(5, tree.size());
    }

    @Test
    void aSkewedTreeUsesIterativeTraversal() {
        var tree = new BinarySearchTree<Integer>();
        for (int i = 0; i < 5_000; i++) {
            tree.insert(i);
        }
        assertEquals(5_000, tree.height());
        assertEquals(4_999, tree.inOrder().getLast());
        assertEquals(4_999, tree.postOrder().getFirst());
    }

    private static BinarySearchTree<Integer> tree(int... values) {
        var tree = new BinarySearchTree<Integer>();
        for (int value : values) {
            tree.insert(value);
        }
        return tree;
    }
}
