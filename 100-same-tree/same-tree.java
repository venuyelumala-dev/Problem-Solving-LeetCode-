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
    public static void inorder(TreeNode z,List<String>l){
        if(z==null){
            l.add("null");
            return;
        }
      
        l.add(String.valueOf(z.val));
          inorder(z.left,l);
        inorder(z.right,l);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        List<String>l1=new ArrayList<>();
        List<String>l2=new ArrayList<>();
        inorder(p,l1);
        inorder(q,l2);
    if(l1.equals(l2)){
        return true;
    }
    return false;
    }
}