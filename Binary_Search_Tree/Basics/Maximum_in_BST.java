package Binary_Search_Tree.Basics;

import Trees.Basics.TreeNode;

public class Maximum_in_BST { // Rightmost Node of the tree

    // TC = O(H), SC = O(1)
    public int findMax(TreeNode root) {
        if (root == null) {
            return -1;
        }

        TreeNode temp = root;

        while (temp.right != null) {
            temp = temp.right;
        }

        return temp.val;
    }
}
