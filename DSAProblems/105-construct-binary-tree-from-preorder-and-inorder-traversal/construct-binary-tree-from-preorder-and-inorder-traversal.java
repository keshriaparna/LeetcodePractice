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
    HashMap<Integer,Integer> map;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        map = new HashMap<>();
        int n = inorder.length;
        for(int i=0;i<n;i++){
            map.put(inorder[i],i);
        }
        return buildTreeHelper(preorder,0,n-1,inorder,0,n-1);
    }
    public TreeNode buildTreeHelper(int[] preorder,int ps,int pe,int[] inorder,int is,int ie){
        if(ps>pe || is>ie) return null;
        TreeNode root = new TreeNode(preorder[ps]);
        int idx = map.get(preorder[ps]);
        int count = idx - is;
        root.left = buildTreeHelper(preorder,ps+1,ps+count,inorder,is,idx-1);
        root.right = buildTreeHelper(preorder,ps+count+1,pe,inorder,idx+1,ie);
        return root;
    }
}