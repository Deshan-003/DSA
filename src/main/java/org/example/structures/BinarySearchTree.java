package org.example.structures;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.function.IntFunction;

public final class BinarySearchTree<T extends Comparable<? super T>> {
    private Node<T> root;
    private int size;

    /** Stores unique values. Returns false when the value already exists. */
    public boolean insert(T value) {
        Objects.requireNonNull(value);
        if (root == null) {
            root = new Node<>(value);
            size++;
            return true;
        }

        Node<T> current = root;
        while (true) {
            int comparison = value.compareTo(current.value);
            if (comparison == 0) {
                return false;
            }
            Node<T> child = comparison < 0 ? current.left : current.right;
            if (child != null) {
                current = child;
            } else {
                if (comparison < 0) {
                    current.left = new Node<>(value);
                } else {
                    current.right = new Node<>(value);
                }
                size++;
                return true;
            }
        }
    }

    public boolean contains(T value) {
        Objects.requireNonNull(value);
        Node<T> current = root;
        while (current != null) {
            int comparison = value.compareTo(current.value);
            if (comparison == 0) {
                return true;
            }
            current = comparison < 0 ? current.left : current.right;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public List<T> inOrder() {
        return traverse(Order.IN);
    }

    public T[] toArray(IntFunction<T[]> arrayFactory) {
        return inOrder().toArray(arrayFactory);
    }

    private List<T> traverse(Order order) {
        List<T> result = new ArrayList<>(size);
        if (root == null) {
            return result;
        }

        // Each frame marks one of the three positions where a recursive walk can visit a node.
        Deque<Frame<T>> stack = new ArrayDeque<>();
        stack.push(new Frame<>(root, Order.PRE));
        while (!stack.isEmpty()) {
            Frame<T> frame = stack.pop();
            Node<T> node = frame.node();
            if (frame.position() == order) {
                result.add(node.value);
            }
            switch (frame.position()) {
                case PRE -> {
                    stack.push(new Frame<>(node, Order.IN));
                    if (node.left != null) {
                        stack.push(new Frame<>(node.left, Order.PRE));
                    }
                }
                case IN -> {
                    stack.push(new Frame<>(node, Order.POST));
                    if (node.right != null) {
                        stack.push(new Frame<>(node.right, Order.PRE));
                    }
                }
                case POST -> { }
            }
        }
        return result;
    }

    private enum Order { PRE, IN, POST }

    private record Frame<T>(Node<T> node, Order position) {}

    private static final class Node<T> {
        private T value;
        private Node<T> left;
        private Node<T> right;

        private Node(T value) {
            this.value = value;
        }
    }
}
