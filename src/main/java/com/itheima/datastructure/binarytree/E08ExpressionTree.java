package com.itheima.datastructure.binarytree;

import java.util.LinkedList;

public class E08ExpressionTree {


   /*  public TreeNode constructExpressionTree(String[] tokens) {
        LinkedList<TreeNode> stack = new LinkedList<>();
        for (String t : tokens) {
            switch (t) {
                case "+", "-", "*", "/" -> {
                    TreeNode right = stack.pop();
                    TreeNode left = stack.pop();
                    TreeNode root = new TreeNode(left, t, right);
                    stack.push(root);
                }
                default -> {
                    stack.push(new TreeNode(t));
                }
            }
        }
        return stack.pop();
    } */
}
