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

class Solution 
{
    public long kthLargestLevelSum(TreeNode root, int k) 
    {
        Queue<TreeNode> q=new LinkedList<>();
        List<Long> list=new ArrayList<>();
        q.offer(root);
        while(!q.isEmpty())
        {
             long sum=0;
            int len=q.size();
            for(int i=0;i<len;i++)
            {
                TreeNode node=q.poll();
                sum=sum+node.val;
                if(node.left!=null)
                {
                    q.offer(node.left);
                }
                if(node.right!=null)
                {
                    q.offer(node.right);
                }
            }
            list.add(sum);
            
        }
        list.sort(Collections.reverseOrder());
        if (list.size() < k) {
    return -1;
}
        return list.get(k-1);
        
    }
}
