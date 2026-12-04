package org.bst;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class OrderIndex {

    private Node root;

    public OrderIndex() {
    }

    public OrderIndex(Node root) {
        this.root = root;
    }

    public Node root() {
        return root;
    }

    /** Inserts an order ID. Duplicate IDs are ignored. */
    public void insert(int orderId) {
        if (contains(orderId)) {
            return;
        }
        if (root == null) {
            root = new Node(orderId);
            return;
        }
        Node current = root;
        while (true) {
            current.size++;
            if (orderId < current.key) {
                if (current.left == null) {
                    current.left = new Node(orderId);
                    return;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node(orderId);
                    return;
                }
                current = current.right;
            }
        }
    }

    public boolean contains(int orderId) {
        Node current = root;
        while (current != null) {
            if (orderId == current.key) {
                return true;
            }
            current = orderId < current.key ? current.left : current.right;
        }
        return false;
    }

    /** Returns the k-th smallest order ID (1-based). */
    public int kthOrder(int k) {
        if (k < 1 || k > size()) {
            throw new IllegalArgumentException("k out of range: " + k);
        }
        Node current = root;
        while (true) {
            int leftSize = current.left == null ? 0 : current.left.size;
            if (k <= leftSize) {
                current = current.left;
            } else if (k == leftSize + 1) {
                return current.key;
            } else {
                k -= leftSize + 1;
                current = current.right;
            }
        }
    }

    /** Returns all order IDs in ascending order. */
    public List<Integer> inOrderKeys() {
        List<Integer> keys = new ArrayList<>();
        Deque<Node> stack = new ArrayDeque<>();
        Node current = root;
        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            keys.add(current.key);
            current = current.right;
        }
        return keys;
    }

    public int size() {
        return root == null ? 0 : root.size;
    }

    /** Number of levels; an empty index has height 0. */
    public int height() {
        if (root == null) {
            return 0;
        }
        int height = 0;
        Deque<Node> level = new ArrayDeque<>();
        level.add(root);
        while (!level.isEmpty()) {
            height++;
            for (int i = level.size(); i > 0; i--) {
                Node node = level.poll();
                if (node.left != null) level.add(node.left);
                if (node.right != null) level.add(node.right);
            }
        }
        return height;
    }
}