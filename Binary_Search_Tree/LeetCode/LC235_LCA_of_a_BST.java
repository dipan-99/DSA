package Binary_Search_Tree.LeetCode;

import Trees.Basics.TreeNode;

public class LC235_LCA_of_a_BST {
    
    // Recursive
    public TreeNode lowestCommonAncestorSOL1(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;

        int curr = root.val;

        if (curr < p.val && curr < q.val) return lowestCommonAncestorSOL1(root.right, p, q);

        if (curr > p.val && curr > q.val) return lowestCommonAncestorSOL1(root.left, p, q);

        return root;
    }

    // Iterative
    public TreeNode lowestCommonAncestorSOL2(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val < root.val && q.val < root.val) root = root.left;

            else if (p.val > root.val && q.val > root.val) root = root.right;

            else return root;
        }
        return null;
    }
}
