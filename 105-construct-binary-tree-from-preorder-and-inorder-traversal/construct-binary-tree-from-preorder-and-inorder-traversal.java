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

    int index = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }

        return construction(map, preorder, 0, inorder.length - 1);
    }
    public TreeNode construction(HashMap<Integer, Integer> map, int[] preorder, int start, int end){

        if(start > end) return null;
        int val = preorder[index++];
        TreeNode node = new TreeNode(val);

        int ind = map.get(val);

        node.left = construction(map, preorder, start, ind - 1);
        node.right = construction(map, preorder, ind + 1, end);

        return node;
    }
}