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
    int count = 0;
    public int pathSum(TreeNode root, int targetSum) {
        traversal(root, (long)targetSum);
        return count;
    }
    public void traversal(TreeNode root, long targetSum){
        if(root == null) return;
        dfs(root, targetSum);
        traversal(root.left, targetSum);
        traversal(root.right, targetSum);

    }
    public void dfs(TreeNode root, long targetSum){
        if(root == null) return;
        if(targetSum == root.val){
            count++;
        }

        dfs(root.left, targetSum - root.val);
        dfs(root.right, targetSum - root.val);
    }
}