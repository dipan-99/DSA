package Binary_Search_Tree.Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import Trees.Basics.TreeNode;

public class Floor_and_Ceil_in_BST {
    public List<Integer> floorCeilOfBST(TreeNode root, int key) {
        return new ArrayList<>(Arrays.asList(floor(root, key), ceil(root, key)));
    }

    int floor(TreeNode root, int key) {
        int floorVal = -1;

        while(root != null) {
            if (root.val == key) {
                floorVal = root.val;
                return floorVal;
            }

            if (root.val < key) {
                floorVal = root.val;
                root = root.right;
            } else root = root.left;
        }

        return floorVal;
    }

    int ceil(TreeNode root, int key) {
        int ceilVal = -1;

        while(root != null) {
            if (root.val == key) {
                ceilVal = root.val;
                return ceilVal;
            }

            if (root.val < key) {
                root = root.right;
            } else {
                ceilVal = root.val;
                root = root.left;
            }
        }

        return ceilVal;
    }
}
