
public class ValidateBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Check whether the tree is a valid BST
    static boolean isValidBST(Node root, long min, long max) {
        if (root == null) {
            return true;
        }

        if (root.data <= min || root.data >= max) {
            return false;
        }

        return isValidBST(root.left, min, root.data)
            && isValidBST(root.right, root.data, max);
    }

    public static void main(String[] args) {

        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);

        root.right.left = new Node(6);
        root.right.right = new Node(20);

        System.out.println("Is Valid BST: " +
            isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE));

        // Correct the invalid node
        root.right.left = new Node(12);

        System.out.println("After correction: " +
            isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE));
    }
}
