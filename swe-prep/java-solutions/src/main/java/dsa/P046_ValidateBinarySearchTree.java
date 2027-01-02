package dsa;

// LC 98 — Validate Binary Search Tree
// Previously solved (May 16); reviewed solution on 2027-01-02 → Recode Due cold
// Time: O(N) | Space: O(H) recursion stack (O(log N) balanced, O(N) skewed)
// Recode-B (2027-01-04): write cold from memory; also know nullable Integer bounds (handles full long range)
// and inorder traversal strictly-increasing check.
public class P046_ValidateBinarySearchTree {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public boolean isValidBST(TreeNode root) {
        return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean valid(TreeNode root, long min, long max) {
        if (root == null) return true;
        if (root.val >= max || root.val <= min) return false;
        return valid(root.left, min, root.val) && valid(root.right, root.val, max);
    }
}
