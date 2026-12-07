package Binary_Search_Tree.Basics;

import Trees.Basics.TreeNode;

public class Kth_Largest_Element_in_a_BST {
    int count = 0;
    int ans = -1;

    public int kthLargest(TreeNode root, int k) {
        traverse(root, k);
        return ans;
    }

    void traverse(TreeNode root, int k) {
        if (root == null || count >= k) return;

        traverse(root.right, k);

        count++;

        if (count == k) {
            ans = root.val;
            return;
        }

        traverse(root.left, k);
    }
}
