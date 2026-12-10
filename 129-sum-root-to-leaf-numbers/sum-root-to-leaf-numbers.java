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
    public int sumNumbers(TreeNode root) {
        return dfs(root, new StringBuilder());
    }
    public int dfs(TreeNode root, StringBuilder sb){
        if(root == null) return 0;
        sb.append(root.val);
        if(root.left == null && root.right == null){
            
            int number = Integer.parseInt(sb.toString());
            sb.deleteCharAt(sb.length() - 1);
            return number;
        }
        
        int left = dfs(root.left, sb);
        int right = dfs(root.right, sb);
        sb.deleteCharAt(sb.length() - 1);
        return left + right;
    }
}