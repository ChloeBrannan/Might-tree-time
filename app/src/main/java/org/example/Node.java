package org.example;

public class Node {
    public Squirrel data;
    public Node left;
    public Node right;

    public Node(Squirrel s) {
        this.data = s;
    }

    public void set_left(Node n) {
        left = n;
    }

    public void set_right(Node n) {
        right = n;
    }

    public Node left() {
        return this.left;
    }

    public Node right() {
        return this.right;
    }
}