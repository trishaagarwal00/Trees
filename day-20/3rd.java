import java.util.*;

class Solution {
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode,TreeNode> Parentmap=new HashMap<>();
        makeParent(root,null,Parentmap);
        Queue<TreeNode>queue=new LinkedList<>();
        List<Integer>list=new ArrayList<>();
        Set<TreeNode>visited=new HashSet<>();
        queue.add(target);
        visited.add(target);
        int currlevel=0;
        while(!queue.isEmpty())
    {
          int size=queue.size();
            if(currlevel==k)
            {
            for(int i=0;i<size;i++)
            {
                TreeNode node=queue.poll();
                list.add(node.val);

            }
            return list;
            }

           for(int i=0;i<size;i++)
            {
                TreeNode node=queue.poll();
                if(node.left!=null&&!visited.contains(node.left))
                {
                    queue.add(node.left);
                    visited.add(node.left);
                }
                if(node.right!=null&&!visited.contains(node.right))
                {
                    queue.add(node.right);
                    visited.add(node.right);
                }
            TreeNode parent=Parentmap.get(node);
            if(parent!=null&&!visited.contains(parent))
            {
                queue.add(parent);
                visited.add(parent);
            }
            }
            currlevel++;
    }
    return list;
    }
    private void makeParent(TreeNode node,TreeNode parent,Map<TreeNode,TreeNode> Parentmap)
    {
        if(node==null)
        return;
        if(node!=null)
        Parentmap.put(node,parent);
        makeParent(node.left,node,Parentmap);
        makeParent(node.right,node,Parentmap);
    }
}