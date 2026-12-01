package Binary_Search_Tree.Basics;

import Trees.Basics.TreeNode;

public class Search_in_BST {

    // Reccursive
    boolean search(TreeNode root, int x) {
        if (root == null) return false;

        if (root.val == x) return true;

        if (x < root.val) return search(root.left, x);

        return search(root.right, x);
    }

    // Iterative
    boolean search2(TreeNode root, int x) {
        while (root != null) {
            if (root.val == x) return true;

            if (x < root.val) root = root.left;
            else root = root.right;
        }

        return false;
    }
}
