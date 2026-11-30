import java.util.ArrayList;

import org.w3c.dom.Node;

class Solution {

    boolean isLeaf(Node root) {
        return root.left == null && root.right == null;
    }

    void leftBoundary(Node root, ArrayList<Integer> ans) {
        Node curr = root.left;

        while (curr != null) {
            if (!isLeaf(curr)) {
                ans.add(curr.data);
            }

            if (curr.left != null) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
    }

    void leafBoundary(Node root, ArrayList<Integer> ans) {
        if (root == null) return;

        if (isLeaf(root)) {
            ans.add(root.data);
            return;
        }

        leafBoundary(root.left, ans);
        leafBoundary(root.right, ans);
    }

    void rightBoundary(Node root, ArrayList<Integer> ans) {
        Node curr = root.right;
        ArrayList<Integer> temp = new ArrayList<>();

        while (curr != null) {
            if (!isLeaf(curr)) {
                temp.add(curr.data);
            }

            if (curr.right != null) {
                curr = curr.right;
            } else {
                curr = curr.left;
            }
        }

        // Reverse order
        for (int i = temp.size() - 1; i >= 0; i--) {
            ans.add(temp.get(i));
        }
    }

    ArrayList<Integer> boundaryTraversal(Node root) {

        ArrayList<Integer> ans = new ArrayList<>();

        if (root == null) return ans;

        if (!isLeaf(root)) {
            ans.add(root.data);
        }

        leftBoundary(root, ans);

        leafBoundary(root, ans);

        rightBoundary(root, ans);

        return ans;
    }
}