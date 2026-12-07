package Binary_Search_Tree.LeetCode;

import Trees.Basics.TreeNode;

public class LC230_Kth_Smallest_Element_in_a_BST {
    int count = 0;
    int ans = -1;

    public int kthSmallest(TreeNode root, int k) {
        inorder(root, k);
        return ans;
    }

    void inorder(TreeNode root, int k) {
        if (root == null || count >= k) return;

        inorder(root.left, k);

        count++;

        if (count == k) {
            ans = root.val;
            return;
        }

        inorder(root.right, k);
    }
}
