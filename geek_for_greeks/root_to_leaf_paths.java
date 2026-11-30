/* Definition for Node
class Node
{
    int data;
    Node left;
    Node right;
    Node(int val)
    {
        this.data = val;
        left = null;
        right = null;
    }
}
*/

class Solution {
    public ArrayList<ArrayList<Integer>> paths(Node root) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> path = new ArrayList<>();
        
        dfs(root,ans,path);
        return ans;
    }
    void dfs(Node node ,ArrayList<ArrayList<Integer>> ans,ArrayList<Integer> path){
        
        if(node==null){
            return;
        }
        path.add(node.data);
        if(node.left==null && node.right==null){
            ans.add(new ArrayList<>(path));
        }
        else{
            dfs(node.left,ans,path);
            dfs(node.right,ans,path);
        }
        
        //backtracking:
        path.remove(path.size()-1);
        
    }
}