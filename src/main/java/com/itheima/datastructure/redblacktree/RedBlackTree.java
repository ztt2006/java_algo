package com.itheima.datastructure.redblacktree;

import static com.itheima.datastructure.redblacktree.RedBlackTree.Color.BLACK;
import static com.itheima.datastructure.redblacktree.RedBlackTree.Color.RED;

public class RedBlackTree {
    enum Color {
        RED, BLACK
    }

    private Node root;

    private static class Node {
        int key;
        Object value;
        Node left;
        Node right;
        Node parent;
        Color color = RED;

        //     是否是左孩子
        boolean isLeftChild() {
            return parent != null && parent.left == this;
        }

        //     叔叔
        Node uncle() {
            if (parent == null || parent.parent == null) {
                return null;
            }
            if (parent.isLeftChild()) {
                return parent.parent.right;
            } else {
                return parent.parent.left;
            }
        }

        //     兄弟
        Node sibling() {
            if (parent == null) {
                return null;
            }
            if (this.isLeftChild()) {
                return parent.right;
            } else {
                return parent.left;
            }
        }
    }

    //     判断红
    boolean isRed(Node node) {
        return node != null && node.color == RED;
    }

    //     判断黑
    boolean isBlack(Node node) {
        return node == null || node.color == BLACK;
    }

    //     右旋
    private void rightRotate(Node node) {
        Node parent = node.parent;
        Node left = node.left;
        Node leftRight = left.right;
        if (leftRight != null) {
            leftRight.parent = node;
        }
        left.right = node;
        left.parent = node.parent;
        node.left = leftRight;
        node.parent = left;
    }

    //     左旋
    private void leftRotate(Node node) {

    }
}
