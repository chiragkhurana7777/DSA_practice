/* Structure of binary tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    void markParents(HashMap<Node ,Node> parent_track,Node root){
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            Node current=queue.poll();
            if(current.left!=null){
                parent_track.put(current.left,current);
                queue.offer(current.left);
            }    
            if(current.right!=null){
                parent_track.put(current.right,current);
                queue.offer(current.right);
            }    
        }
    }
    Node findTarget(Node root,int target){
        if(root==null) return null;
        
        if(root.data==target) return root;
        
        Node left = findTarget(root.left,target);
        if(left!=null) return left;
        
        return findTarget(root.right,target);
        
    }
    public int minTime(Node root, int target) {
        if(root==null) return 0;
        
        HashMap<Node, Node> parent_track = new HashMap<>();
        markParents(parent_track,root);
        
        Node targetnode = findTarget(root,target);
        if(targetnode==null) return 0;
        
        //start BFS:
        HashSet<Node> visited = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();
        queue.offer(targetnode);
        visited.add(targetnode);
        
        int time=0;
        while(!queue.isEmpty()){
            int size=queue.size();
            Boolean burned=false;
            
            for(int i=0;i<size;i++){
                Node current=queue.poll();
                if(current.left!=null && !visited.contains(current.left)){
                    queue.offer(current.left);
                    visited.add(current.left);
                    burned=true;
                }
                if(current.right!=null && !visited.contains(current.right)){
                    queue.offer(current.right);
                    visited.add(current.right);
                    burned=true;
                }
                Node parent=parent_track.get(current);
                if(parent!=null && !visited.contains(parent)){
                    queue.offer(parent);
                    visited.add(parent);
                    burned=true;
                }
            }
            if(burned) time++;
        }
        return time;
        
    }
}