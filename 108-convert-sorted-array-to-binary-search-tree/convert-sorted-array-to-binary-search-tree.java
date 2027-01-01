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
    public TreeNode sortedArrayToBST(int[] nums) {
        int n=nums.length;
        if(n==0) return null;
        return getBST(nums,0,n-1);
    }
    private TreeNode getBST(int[] arr,int s,int e){
        if(s > e) return null;

        int m = (s + e)/2;
        TreeNode bst=new TreeNode(arr[m]);
        bst.left=getBST(arr,s,m-1);
        bst.right=getBST(arr,m+1,e);
        return bst;
    }
}