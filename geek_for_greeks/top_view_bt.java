/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
} */
class Tuple{
    Node node;
    int col;
    Tuple(Node node,int col){
        this.node=node;
        this.col=col;
    }
}
class Solution { // O(nlogn) due to treemap
    public ArrayList<Integer> topView(Node root) {
        if(root==null) return new ArrayList<Integer>();
        
        TreeMap<Integer,Integer> map = new TreeMap<>();
        Queue<Tuple> queue = new LinkedList<>();
        
        queue.offer(new Tuple(root,0));
        while(!queue.isEmpty()){
            Tuple tuple = queue.poll();
            Node node = tuple.node;
            int col = tuple.col;
            
            if(!map.containsKey(col)){
                map.put(col,node.data);
            }
            if(node.left!=null) queue.offer(new Tuple(node.left,col-1));
            if(node.right!=null) queue.offer(new Tuple(node.right,col+1));
            
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(Integer x : map.values()){
            ans.add(x);
        }
        return ans;
        
    }
}
// O(n) because of HashMap and space O(n) in both
class Solution1 {
    public ArrayList<Integer> topView(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if(root==null) return ans;
        
        HashMap<Integer,Integer> map = new HashMap<>();
        Queue<Tuple> queue = new LinkedList<>();
        
        int min=0,max=0;
        
        queue.offer(new Tuple(root,0));
        while(!queue.isEmpty()){
            Tuple tuple = queue.poll();
            Node node = tuple.node;
            int col = tuple.col;
            
            if(!map.containsKey(col)){
                map.put(col,node.data);
            }
            
            min=Math.min(min,col);
            max=Math.max(max,col);
            
            if(node.left!=null) queue.offer(new Tuple(node.left,col-1));
            if(node.right!=null) queue.offer(new Tuple(node.right,col+1));
            
        }
        for(int i=min;i<=max;i++){
            ans.add(map.get(i));
        }
        return ans;
        
    }
}