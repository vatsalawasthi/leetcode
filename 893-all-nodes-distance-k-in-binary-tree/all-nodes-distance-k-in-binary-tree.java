/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    List<Integer> ans = new ArrayList<>();
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        find(root, target, k);
        return ans;
    }

    // Finds target and calculates distance from ancestors
    public int find(TreeNode root, TreeNode target, int k) {

        if (root == null) {
            return -1;
        }

        // Target found
        if (root == target) {
            dfs(root, k);
            return 0;
        }

        int left = find(root.left, target, k);

        if (left != -1) {

            if (left + 1 == k) {
                ans.add(root.val);
            } else {
                dfs(root.right, k - left - 2);
            }

            return left + 1;
        }

        int right = find(root.right, target, k);

        if (right != -1) {

            if (right + 1 == k) {
                ans.add(root.val);
            } else {
                dfs(root.left, k - right - 2);
            }

            return right + 1;
        }

        return -1;
    }

    // Finds nodes at distance k downwards
    public void dfs(TreeNode root, int k) {

        if (root == null || k < 0) {
            return;
        }

        if (k == 0) {
            ans.add(root.val);
            return;
        }

        dfs(root.left, k - 1);
        dfs(root.right, k - 1);
    }
}