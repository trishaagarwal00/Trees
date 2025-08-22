import java.util.*; 

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    static class Pair {
        TreeNode node;
        long ind;  
        Pair(TreeNode node, long ind) {
            this.node = node;
            this.ind = ind;
        }
    }

    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, 0L));

        int ans = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            long min = queue.peek().ind; 
            long first = 0, last = 0;

            for (int i = 0; i < size; i++) {
                Pair p = queue.poll();
                long in = p.ind - min;  
                TreeNode node = p.node;

                if (i == 0) first = in;
                if (i == size - 1) last = in;

                if (node.left != null)
                    queue.add(new Pair(node.left, 2 * in + 1));
                if (node.right != null)
                    queue.add(new Pair(node.right, 2 * in + 2));
            }
            ans = Math.max(ans, (int)(last - first + 1));
        }

        return ans;
    }
}
