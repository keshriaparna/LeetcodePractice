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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        map = new HashMap<>();
        int n = inorder.length;
        for(int i=0;i<n;i++){
            map.put(inorder[i],i);
        }
        return buildTreeHelper(postorder,0,n-1,inorder,0,n-1);
    }
    public TreeNode buildTreeHelper(int[] postorder,int ps,int pe,int[] inorder,int is,int ie){
        if(ps>pe || is>ie) return null;
        TreeNode root = new TreeNode(postorder[pe]);
        int idx = map.get(postorder[pe]);
        int count = idx - is;
        root.left = buildTreeHelper(postorder,ps,ps+count-1,inorder,is,idx-1);
        root.right = buildTreeHelper(postorder,ps+count,pe-1,inorder,idx+1,ie);
        return root;
    }
}