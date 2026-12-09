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
    List<Integer> ans;
    // for post order : print left , right, root
    public List<Integer> postorderTraversal(TreeNode root) {
       ans = new ArrayList<>();
       postOrder(root);
       return ans;
    }

    private void postOrder(TreeNode root){
        if(root==null) return;

        postOrder(root.left);
        postOrder(root.right);
        ans.add(root.val);
    }
}