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
    int sum=Integer.MIN_VALUE; // when only negative values are there it will return 0 but it must return the top most negative values
    public int maxPathSum(TreeNode root) {
        maxsum(root);
        return sum;
    }
    int maxsum(TreeNode root){
        if(root==null){
            return 0;
        }

        int lsum=Math.max(0,maxsum(root.left)); // if there are negative values we won't accept it and break them so comparing with zero.
        int rsum=Math.max(0,maxsum(root.right));

        sum=Math.max(sum,lsum+rsum+root.val);

        return root.val+ Math.max(lsum,rsum); // we are comparing lh and rh because in a path we can choose only one side,

    }
}