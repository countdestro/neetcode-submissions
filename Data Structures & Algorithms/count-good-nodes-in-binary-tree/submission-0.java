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

class Solution {
    public int goodNodes(TreeNode root) 
    {
        return dfs(root,root.val);
    }
    public int dfs(TreeNode node,int count)
    {
       if(node==null)
       {
        return 0;
       }
       int res=(node.val>=count)?1:0;
       count=Math.max(node.val,count);
       res+=dfs(node.left,count);
       res+=dfs(node.right,count);
       return res;
    }
}
