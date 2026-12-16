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
    static class TreeInfo{
        int ht;
        int dia;
        TreeInfo(int ht,int dia){
            this.ht=ht;
            this.dia=dia;
        }
    }
    public TreeInfo diameter(TreeNode root){
        if(root==null){
            return new TreeInfo(0,0);
        }
        
        TreeInfo left=diameter(root.left);
        TreeInfo right=diameter(root.right);
        int myht=Math.max(left.ht,right.ht)+1;
        int dia1=left.dia;
        int dia2=right.dia;
        int dia3=left.ht+right.ht+1;
        int mydia=Math.max(dia3,Math.max(dia1,dia2));
        TreeInfo myInfo=new TreeInfo(myht,mydia);
        return myInfo;
    }
    public int diameterOfBinaryTree(TreeNode root) {
        TreeInfo ans=diameter(root);
        return ans.dia-1;
    }
}