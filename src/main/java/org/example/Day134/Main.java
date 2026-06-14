package org.example.Day134;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/*
Given a binary tree, find a minimum path sum from root to a leaf
 */
public class Main {

    public static int minSum = Integer.MAX_VALUE;

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {};
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static int minimumPathSum(TreeNode root) {
        return dfs(root, 0);
    }

    public static int dfs(TreeNode root, int sumPath) {
        if(root == null) return sumPath;

        sumPath+=root.val;

        if(root.left == null && root.right == null) {
            minSum = Math.min(minSum, sumPath);
        }

        dfs(root.left, sumPath);
        dfs(root.right, sumPath);
        return minSum;
    }

    public static void main(String[] args) {
        TreeNode node2 = new TreeNode(1, new TreeNode(-1), new TreeNode(-10));
        TreeNode node1 = new TreeNode(5, null, node2);
        TreeNode node0 = new TreeNode(5, null, new TreeNode(2));
        TreeNode root = new TreeNode(10, node0, node1);
        System.out.println(minimumPathSum(root));
    }

}
