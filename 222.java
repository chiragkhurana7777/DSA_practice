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
    public int countNodes(TreeNode root) {
        if(root==null) return 0;

        int left=getleftheight(root);
        int right=getrightheight(root);

        if(left==right) return (int)Math.pow(2,left) -1;

        return 1 + countNodes(root.left)+countNodes(root.right);
        
    }

    int getleftheight(TreeNode root){
        int count=1;
        while(root.left!=null){
            count++;
            root=root.left;
        }
        return count;
    }
    int getrightheight(TreeNode root){
        int count=1;
        while(root.right!=null){
            count++;
            root=root.right;
        }
        return count;
    }
}