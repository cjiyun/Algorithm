import java.util.Arrays;

class Solution {
    static class Node {
        int id, x, y;
        Node left, right;
        
        Node(int id, int x, int y) {
            this.id = id;
            this.x = x;
            this.y = y;
        }
    }
    
    private int preIdx = 0, postIdx = 0;
    
    public int[][] solution(int[][] nodeinfo) {
        int n = nodeinfo.length;
        Node[] nodes = new Node[n];
        
        for (int i = 0; i < n; i++) {
            nodes[i] = new Node(i + 1, nodeinfo[i][0], nodeinfo[i][1]);
        }
        
        Arrays.sort(nodes, (a, b) -> {
            if (a.y != b.y) {
                return Integer.compare(b.y, a.y);
            }
            
            return Integer.compare(a.x, b.x);
        });
        
        Node root = nodes[0];
        
        for (int i = 1; i < n; i++) {
            insert(root, nodes[i]);
        }
        
        int[][] ans = new int[2][n];
        
        preorder(root, ans[0]);
        postorder(root, ans[1]);
        
        return ans;
    }
    
    private void insert(Node parent, Node child) {
        if (child.x < parent.x) {
            if (parent.left == null) parent.left = child;
            else insert(parent.left, child);
        } else {
            if (parent.right == null) parent.right = child;
            else insert(parent.right, child);
        }
    }
    
    private void preorder(Node node, int[] result) {
        if (node == null) return;
        
        result[preIdx++] = node.id;
        preorder(node.left, result);
        preorder(node.right, result);
    }
    
    private void postorder(Node node, int[] result) {
        if (node == null) return;
        
        postorder(node.left, result);
        postorder(node.right, result);
        result[postIdx++] = node.id;
    }
}