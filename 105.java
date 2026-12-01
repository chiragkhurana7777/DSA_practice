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
    HashMap<Integer,Integer> map = new HashMap<>();
    int preindex=0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        TreeNode root = construct(preorder,0,inorder.length-1);
        return root;
    }   
    private TreeNode construct(int[] preorder,int start,int end){
        if(start>end){
            return null;
        }

        int rootVal = preorder[preindex++];
        TreeNode root = new TreeNode(rootVal);

        int mid=map.get(rootVal);
        root.left=construct(preorder,start,mid-1);  
        root.right=construct(preorder,mid+1,end);

        return root;

    }
}