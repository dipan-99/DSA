package Binary_Search_Tree.LeetCode;

import Trees.Basics.TreeNode;

public class LC700_Search_in_a_Binary_Search_Tree {

    // TC =	O(H), SC = O(1)
    public TreeNode searchBST(TreeNode root, int val) {
        while (root !=  null) {
            if (root.val == val) return root;

            if (root.val < val) root = root.right;
            else root = root.left;
        }

        return root;
    }
}
