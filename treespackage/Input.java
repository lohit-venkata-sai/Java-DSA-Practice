package treespackage;

public class Input {
    public static void main(String[] args) {
        int[] arr = { 7, 3, 2, 6, 5, 9, 1 };
        Tree tree = new Tree(arr[0]);
        for (int i = 1; i < arr.length; i++) {
            tree.addElement(arr[i]);
        }
        System.out.println("---");
        tree.inOrderTrans(tree.root);
        System.out.println("---");
        tree.postOrderTrans(tree.root);
        System.out.println("---");
        tree.preOrderTrans(tree.root);
    }
}
