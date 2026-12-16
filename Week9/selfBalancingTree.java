import java.util.Scanner;

public class selfBalancingTree {
    static class Node {
        int val;
        int ht;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
            this.ht = 0;
        }
    }

    public static int height(Node root) {
        return root == null ? -1 : root.ht;
    }

    public static int balanceFactor(Node root) {
        return root == null ? 0 : height(root.left) - height(root.right);
    }

    private static void updateHeight(Node root) {
        root.ht = 1 + Math.max(height(root.left), height(root.right));
    }

    private static Node rotateRight(Node root) {
        Node newRoot = root.left;
        Node middle = newRoot.right;

        newRoot.right = root;
        root.left = middle;

        updateHeight(root);
        updateHeight(newRoot);
        return newRoot;
    }

    private static Node rotateLeft(Node root) {
        Node newRoot = root.right;
        Node middle = newRoot.left;

        newRoot.left = root;
        root.right = middle;

        updateHeight(root);
        updateHeight(newRoot);
        return newRoot;
    }

    public static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        } else {
            return root;
        }

        updateHeight(root);
        int balance = balanceFactor(root);

        if (balance > 1) {
            if (val > root.left.val) {
                // Left Right: rotate the left child before rotating the root.
                root.left = rotateLeft(root.left);
            }
            // Left Left.
            return rotateRight(root);
        }
        if (balance < -1) {
            if (val < root.right.val) {
                // Right Left: rotate the right child before rotating the root.
                root.right = rotateRight(root.right);
            }
            // Right Right.
            return rotateLeft(root);
        }
        return root;
    }

    private static void preOrder(Node root, StringBuilder output) {
        if (root == null) {
            return;
        }
        if (output.length() > 0) {
            output.append(' ');
        }
        output.append(root.val);
        preOrder(root.left, output);
        preOrder(root.right, output);
    }

    // Local runner: n, n initial values, then the value to insert.
    // Build the initial AVL tree by inserting the initial values in order.
    // Print the resulting tree in preorder (root, left, right).
    // Example input: 4 / 3 2 4 5 / 6. Output: 3 2 5 4 6.
    // The exercise itself only requires insert(root, val) to return the new root.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Node root = null;
        for (int i = 0; i < n; i++) {
            root = insert(root, sc.nextInt());
        }
        root = insert(root, sc.nextInt());

        StringBuilder output = new StringBuilder();
        preOrder(root, output);
        System.out.println(output);
    }
}
