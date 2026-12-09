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
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null) return 0;

        int maxHeightFromLeftOfRoot = maxHeightOfBT(root.left);
        int maxHeightFromRightOfRoot = maxHeightOfBT(root.right);
        int includingRoot = maxHeightFromLeftOfRoot + maxHeightFromRightOfRoot;
        int excludingRoot = Math.max(
            diameterOfBinaryTree(root.left),diameterOfBinaryTree(root.right)
            );
        return Math.max(includingRoot,excludingRoot);    
    }

    private int maxHeightOfBT(TreeNode root){
        if(root==null) return 0;

        int leftHeight = maxHeightOfBT(root.left);
        int rightHeight = maxHeightOfBT(root.right);

        return 1+Math.max(leftHeight,rightHeight);
    }
}
