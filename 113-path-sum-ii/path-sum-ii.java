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
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        dfs(root, new ArrayList<>(), targetSum);
        return result;
    }

    public void dfs(TreeNode root, List<Integer> list, int targetSum){
        if(root == null) return;
        list.add(root.val);

        if(root.left == null && root.right == null && targetSum == root.val){
            result.add(new ArrayList<>(list));
        }
        else{

        
            dfs(root.left, list, targetSum - root.val);
            dfs(root.right, list, targetSum - root.val);
        }
        
        list.remove(list.size() - 1);
    }
}