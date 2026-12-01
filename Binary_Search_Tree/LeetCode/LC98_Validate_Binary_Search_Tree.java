package Binary_Search_Tree.LeetCode;

import Trees.Basics.TreeNode;

public class LC98_Validate_Binary_Search_Tree {
    public boolean isValidBST(TreeNode root) {
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean check(TreeNode root, long min, long max) {
        if (root == null) return true;

        if (root.val <= min || root.val >= max) return false;

        boolean left = check(root.left, min, root.val);
        boolean right = check(root.right, root.val, max);

        return left && right;
    }
}
