package org.bst;

public class Node {
    final int key;
    Node left;
    Node right;
    int size = 1;

    Node(int key){
        this.key = key;
    }
}
