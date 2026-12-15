/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isBalanced(TreeNode root) {
        if(root == null) {
            return true;
        }
        int[] res = new int[1];
        int unused = dfs(root, res);
        return res[0] <= 1;
    }

    private int dfs(TreeNode node, int[] res) {
        if(node == null) {
            return 0;
        }
        int left = dfs(node.left, res);
        int right = dfs(node.right, res);
        res[0] = Math.max(res[0], Math.abs(left-right));
        return 1+Math.max(left,right);
    }
}
