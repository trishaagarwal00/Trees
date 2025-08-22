import java.util.*;   

class Node {
    int data;
    Node left, right;
    
    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class Tree {
    public ArrayList<Integer> diagonal(Node root) {
        ArrayList<Integer> ans = new ArrayList<>();
        if (root == null) return ans;
        
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        
        while (!q.isEmpty()) {
            Node node = q.poll();
            
         
            while (node != null) {
                ans.add(node.data);
                
                if (node.left != null) {
                    q.offer(node.left); 
                }
                
                node = node.right; 
            }
        }
        
        return ans;
    }
}
