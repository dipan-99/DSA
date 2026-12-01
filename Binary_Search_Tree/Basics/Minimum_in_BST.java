package Binary_Search_Tree.Basics;

import Trees.Basics.TreeNode;

public class Minimum_in_BST { // Leftmost Node of the tree

    // TC = O(H), SC = O(1)
    public int findMin(TreeNode root) {
        if (root == null) {
            return -1;
        }

        TreeNode temp = root;

        while (temp.left != null) {
            temp = temp.left;
        }

        return temp.val;
    }
}
