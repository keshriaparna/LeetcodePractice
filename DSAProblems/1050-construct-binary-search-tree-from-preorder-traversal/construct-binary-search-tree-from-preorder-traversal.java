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
    public TreeNode bstFromPreorder(int[] preorder) {
        int n = preorder.length;
        return bstFromPreorderHelper(preorder,0,n-1);
    }
    public TreeNode bstFromPreorderHelper(int[] preorder,int startIndex,int endIndex) {
        if(startIndex > endIndex) return null;
        TreeNode root = new TreeNode(preorder[startIndex]);
        int left = startIndex + 1;
        int right = endIndex;

        while (left <= right) {
        int mid = left + (right - left) / 2;

        if (preorder[mid] > preorder[startIndex]) {
            right = mid - 1;
        } else {
            left = mid + 1;
        }
        }
        root.left = bstFromPreorderHelper(preorder,startIndex+1,left-1);
        root.right = bstFromPreorderHelper(preorder,left,endIndex);
        return root;
    }
}