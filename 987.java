class Tuple {
    TreeNode node;
    int row;
    int col;

    // Stores a node along with its row and column coordinates
    Tuple(TreeNode node, int row, int col) {
        this.node = node;
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {

        // Edge case: if tree is empty, return an empty list
        if (root == null) return new ArrayList<>();

        // Outer TreeMap: sorts columns from left to right
        // Inner TreeMap: sorts nodes by row from top to bottom
        // PriorityQueue: sorts overlapping nodes (same row and column) by value
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map =
            new TreeMap<>();

        // Queue is used for BFS traversal
        Queue<Tuple> queue = new LinkedList<>();

        // Root starts at row 0, column 0
        queue.add(new Tuple(root, 0, 0));

        // Process all nodes level by level
        while (!queue.isEmpty()) {

            // Remove the front element from the queue
            Tuple tuple = queue.poll();

            // Extract node and its coordinates
            TreeNode node = tuple.node;
            int row = tuple.row;
            int col = tuple.col;

            // If column doesn't exist, create a new inner TreeMap
            if (!map.containsKey(col)) {
                map.put(col, new TreeMap<>());
            }

            // If row doesn't exist in this column, create a PriorityQueue
            if (!map.get(col).containsKey(row)) {
                map.get(col).put(row, new PriorityQueue<>());
            }

            // Add node value to its corresponding row and column
            // PriorityQueue automatically maintains ascending order
            map.get(col).get(row).offer(node.val);

            // Left child: row increases by 1, column decreases by 1
            if (node.left != null)
                queue.offer(new Tuple(node.left, row + 1, col - 1));

            // Right child: row increases by 1, column increases by 1
            if (node.right != null)
                queue.offer(new Tuple(node.right, row + 1, col + 1));
        }

        // Final answer: each inner list represents one vertical column
        List<List<Integer>> list = new ArrayList<>();

        // TreeMap.values() gives columns in sorted order
        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {

            List<Integer> sublist = new ArrayList<>();

            // Inner TreeMap.values() gives rows in sorted order
            for (PriorityQueue<Integer> pq : rows.values()) {

                // Remove elements in ascending order
                // Handles nodes overlapping at the same row and column
                while (!pq.isEmpty()) {
                    sublist.add(pq.poll());
                }
            }

            // Add the completed vertical column to the final answer
            list.add(sublist);
        }

        return list;
    }
}
