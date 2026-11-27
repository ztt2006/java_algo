package com.itheima.datastructure.binarytree;


import java.util.Stack;

public class E05Leetcode104_2 {
    public int maxDepth(TreeNode root) {
        TreeNode cur = root;
        TreeNode pop = null;
        int max = 0;

        Stack<TreeNode> stack = new Stack<>();
        while (cur != null || !stack.isEmpty()) {
            if (cur != null) {
                stack.push(cur);
                if (stack.size() > max) {
                    max = stack.size();
                }
                cur = cur.left;
            } else {
                TreeNode peek = stack.peek();
                if (peek.right == null || peek.right == pop) {
                    pop = stack.pop();
                } else {
                    cur = peek.right;
                }
            }
        }
        return max;
    }
}
