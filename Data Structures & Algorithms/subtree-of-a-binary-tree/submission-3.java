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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
       if(subRoot == null) {
        return true;
       }
       if(root == null) {
        return false;
       }
       if(subRootCheck(root, subRoot)) {
        return true;
       }
       return isSubtree(root.left,subRoot) || isSubtree(root.right,subRoot);
    }

    private boolean subRootCheck(TreeNode root, TreeNode subRoot) {
        if(root == null && subRoot != null) {
            return false;
        }
        if(root != null && subRoot == null) {
            return false;
        }
        if(root == null && subRoot == null) {
            return true;
        }
        if(root.val != subRoot.val) {
            return false;
        }
        return subRootCheck(root.left, subRoot.left) && subRootCheck(root.right, subRoot.right);
    }
}
