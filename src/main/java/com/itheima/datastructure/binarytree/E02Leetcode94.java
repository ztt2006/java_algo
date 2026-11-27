package com.itheima.datastructure.binarytree;

import java.util.LinkedList;
import java.util.List;

public class E02Leetcode94 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new LinkedList<>();
        TreeNode curr = root;

        LinkedList<TreeNode> stack = new LinkedList<>();

        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                TreeNode pop = stack.pop();
                list.add(pop.val);
                curr = pop.right;
            }
        }
        return list;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(
                new TreeNode(new TreeNode(4), 2, null),
                1,
                new TreeNode(new TreeNode(5), 3, new TreeNode(6))
        );

        E02Leetcode94 e02Leetcode94 = new E02Leetcode94();
        List<Integer> list = e02Leetcode94.inorderTraversal(root);
        System.out.println(list);
    }

}
