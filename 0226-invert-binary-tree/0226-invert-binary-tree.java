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
    public TreeNode invertTree(TreeNode root) {
        if(root == null)
            return root;
        return ans(root);
    }
    public TreeNode ans(TreeNode root){
        if(root == null || (root.left == null && root.right == null))
            return root;
        else{
            TreeNode left = ans(root.left);
            TreeNode right = ans(root.right);
            root.left = right;
            root.right = left;
            return root;
           
        }
    }
}