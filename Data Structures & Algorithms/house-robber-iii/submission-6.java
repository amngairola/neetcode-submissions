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
    int max;

    HashMap<TreeNode , int[] > dp;
    public int rob(TreeNode root) {
        max = 0;

        dp = new HashMap<>();

      int np=  solve(root , true);
      int p = solve(root , false);
      return Math.max(p , np);
    }

    int solve(TreeNode root , boolean canPick){
        if(root == null) return 0;

        if(dp.containsKey(root)){
            int[] cur = dp.get(root);
            if(!canPick) return cur[1];

            return Math.max(cur[0] , cur[1]);
        }

        int np = 0;
       
            int lft = solve(root.left , true);
            int rt  = solve(root.right , true);

            np =  lft + rt;
        

        int p = 0;
        if(canPick){
            int l = solve(root.left , false);
            int r = solve(root.right , false);

            p = root.val + ( l + r );
        }

        dp.put(root, new int[]{p , np});
        return  Math.max(p , np);
    }
}