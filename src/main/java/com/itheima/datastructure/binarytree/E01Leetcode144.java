package com.itheima.datastructure.binarytree;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class E01Leetcode144 {
    public static List<Integer> preorderTraversal(TreeNode root) {
        if (root == null) {
            return null;
        }
        List<Integer> res = new LinkedList<>();
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode pop = stack.pop();
            res.add(pop.val);
            System.out.print(pop.val + " ");
            if (pop.right != null) {
                stack.push(pop.right);
            }
            if (pop.left != null) {
                stack.push(pop.left);
            }
        }
        return res;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(
                new TreeNode(new TreeNode(4), 2, null),
                1,
                new TreeNode(new TreeNode(5), 3, new TreeNode(6))
        );

        LinkedList<TreeNode> stack = new LinkedList<>();

        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                // colorPrintln("去：" + curr.val, 31);
                stack.push(curr);
                curr = curr.left;
            } else {
                TreeNode pop = stack.pop();
                // colorPrintln("回：" + pop.val, 34);
                curr = pop.right;
            }
        }
        List<Integer> res = preorderTraversal(root);
        System.out.println(res);
    }

    private static void colorPrintln(String origin, int color) {
        System.out.printf("\033[%dm%s\033[0m%n", color, origin);
    }
}
