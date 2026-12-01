package com.itheima.datastructure.avltree;

public class AVLTree {
    static class AVLNode {
        int key;
        Object value;
        AVLNode left;
        AVLNode right;
        int height = 1;

        public AVLNode(int key, Object value) {
            this.value = value;
            this.key = key;
        }

        public AVLNode(int key) {
            this.key = key;
        }

        public AVLNode(int key, Object value, AVLNode left, AVLNode right, int height) {
            this.key = key;
            this.value = value;
            this.left = left;
            this.right = right;
            this.height = height;
        }
    }

    private int height(AVLNode node) {
        return node == null ? 0 : node.height;
    }

    //     更新节点高度
    private void updateHeight(AVLNode node) {
        node.height = Math.max(height(node.left), height(node.right)) + 1;
    }

    //     平衡因子 = 左子树高度 - 右子树高度
    private int bf(AVLNode node) {
        return height(node.left) - height(node.right);
    }

    private AVLNode rightRotate(AVLNode node) {
        AVLNode left = node.left;
        AVLNode right = left.right;
        node.left = right;
        left.right = node;
        updateHeight(node);
        updateHeight(left);
        return left;
    }

    private AVLNode leftRotate(AVLNode node) {
        AVLNode right = node.right;
        AVLNode left = right.left;
        node.right = left;
        right.left = node;
        updateHeight(node);
        updateHeight(right);

        return right;
    }

    // 先左旋左子树，再右旋根节点
    private AVLNode leftRightRotate(AVLNode node) {
        node.left = leftRotate(node.left);
        return rightRotate(node);
    }

    // 先右旋右子树，再左旋根节点
    private AVLNode rightLeftRotate(AVLNode node) {
        node.right = rightRotate(node.right);
        return leftRotate(node);
    }

    // 检查节点是否平衡，重新平衡代码
    private AVLNode balance(AVLNode node) {
        if (node == null) {
            return null;
        }
        int bf = bf(node);
        if (bf > 1 && bf(node.left) > 0) {
            return rightRotate(node);
        } else if (bf > 1 && bf(node.left) < 0) {
            node.left = leftRightRotate(node.left);
            return rightRotate(node);
        } else if (bf < -1 && bf(node.right) > 0) {
            node.right = rightLeftRotate(node.right);
            return leftRotate(node);
        } else if (bf < -1 && bf(node.right) < 0) {
            return leftRotate(node);
        }
        return node;
    }

    AVLNode root;

    public void put(int key, Object value) {
        root = doPut(root, key, value);
    }

    private AVLNode doPut(AVLNode node, int key, Object value) {
        //     找到空位，创建新节点
        if (node == null) {
            return new AVLNode(key, value);
        }
        //     key已存在，更新
        if (key == node.key) {
            node.value = value;
            return node;
        }
        //     继续查找
        if (key < node.key) {
            node.left = doPut(node.left, key, value);
        } else {
            node.right = doPut(node.right, key, value);
        }
        updateHeight(node);
        return balance(node);
    }

    public void remove(int key) {
        root = doRemove(root, key);
    }

    private AVLNode doRemove(AVLNode node, int key) {
        if (node == null) {
            return null;
        }
        if (key < node.key) {
            node.left = doRemove(node.left, key);
        } else if (key > node.key) {
            node.right = doRemove(node.right, key);
        } else {
            //     节点有左右子树，删除节点
            if (node.left != null && node.right != null) {
                //     找到后继节点
                AVLNode successor = node.right;
                while (successor.left != null) {
                    successor = successor.left;
                }
                //     交换后继节点和当前节点的值
                node.key = successor.key;
                node.value = successor.value;
                //     删除后继节点
                node.right = doRemove(node.right, successor.key);
            } else {
                //     节点没有左右子树，直接删除节点
                return node.left != null ? node.left : node.right;
            }
        }
        updateHeight(node);
        return balance(node);
    }
}
