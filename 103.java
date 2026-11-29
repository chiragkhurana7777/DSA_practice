import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import javax.swing.tree.TreeNode;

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
class Solution { // not optimal because of :
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        if(root==null) return ans;
        
        boolean flag=true;
        queue.offer(root);
        while(!queue.isEmpty()){
            int size=queue.size();
            List<Integer> sublist = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode node=queue.poll();
                if(flag){
                    sublist.add(node.val);
                }else{
                    sublist.add(0,node.val); // this can lead the code to n^2 while shifting elements.
                }
                if(node.left!=null) queue.offer(node.left);
                if(node.right!=null) queue.offer(node.right);
            }
            ans.add(sublist);
            flag=!flag;
        }
        return ans;
    }
}

class Solution1 {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if(root == null) return ans;

        boolean flag = true;
        queue.offer(root);

        while(!queue.isEmpty()) {

            int size = queue.size();
            List<Integer> sublist = new ArrayList<>(
                Collections.nCopies(size, 0)
            );

            for(int i = 0; i < size; i++) {

                TreeNode node = queue.poll();

                int index = flag ? i : size - 1 - i;
                sublist.set(index, node.val);

                if(node.left != null)
                    queue.offer(node.left);

                if(node.right != null)
                    queue.offer(node.right);
            }

            ans.add(sublist);
            flag = !flag;
        }

        return ans;
    }
}