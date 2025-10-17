package treespackage;

import java.lang.*;

class TreeNode {
    int val;
    TreeNode left = null;
    TreeNode right = null;

    TreeNode(int val) {
        this.val = val;
    }
}

class Tree {
    TreeNode root = null;

    Tree(int val) {
        this.root = new TreeNode(val);
    }

    void addElement(int val) {
        TreeNode curr = this.root;
        TreeNode node = new TreeNode(val);
        TreeNode parent = null;
        while (curr != null) {
            parent = node;
            if (val < curr.val) {
                parent = curr;
                curr = curr.left;
            } else {
                parent = curr;
                curr = curr.right;
            }
        }
        if (val < parent.val) {
            parent.left = node;
        } else {
            parent.right = node;
        }
    }

    void inOrderTrans(TreeNode root) {
        if (root == null)
            return;
        inOrderTrans(root.left);
        inOrderTrans(root.right);
        System.out.println(root.val);
    }

    void postOrderTrans(TreeNode root) {
        if (root == null)
            return;
        postOrderTrans(root.left);
        postOrderTrans(root.right);
        System.out.println(root.val);
    }

    void preOrderTrans(TreeNode root) {
        if (root == null)
            return;
        System.out.println(root.val);
        postOrderTrans(root.left);
        postOrderTrans(root.right);
    }
}