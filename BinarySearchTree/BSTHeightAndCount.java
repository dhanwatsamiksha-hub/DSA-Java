
public class BSTHeightAndCount {

    class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    Node root;

    // Insert a node
    Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Calculate height
    int height(Node root) {
        if (root == null) {
            return 0;
        }

        return 1 + Math.max(height(root.left),
                            height(root.right));
    }

    // Count total nodes
    int countNodes(Node root) {
        if (root == null) {
            return 0;
        }

        return 1 + countNodes(root.left)
                 + countNodes(root.right);
    }

    // Count leaf nodes
    int countLeaves(Node root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        return countLeaves(root.left)
             + countLeaves(root.right);
    }

    public static void main(String[] args) {
        BSTHeightAndCount bst = new BSTHeightAndCount();

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            bst.root = bst.insert(bst.root, value);
        }

        System.out.println("Height: " +
                           bst.height(bst.root));

        System.out.println("Total Nodes: " +
                           bst.countNodes(bst.root));

        System.out.println("Leaf Nodes: " +
                           bst.countLeaves(bst.root));
    }
}
