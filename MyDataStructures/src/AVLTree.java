public class AVLTree<T extends Comparable<T>> {
    private AVLNode<T> root;

    public AVLTree() {
        root = null;
    }

    public void insert(T x) {
        root = insert(x, root);
    }

    private AVLNode<T> insert(T x, AVLNode<T> t) {
        if (t == null) {
            return new AVLNode<>(x);
        }

        if (x.compareTo(t.data) < 0) {
            t.left = insert(x, t.left);
        } else if (x.compareTo(t.data) > 0) {
            t.right = insert(x, t.right);
        } else {
            return t; 
        }

        // Update height
        t.height = 1 + Math.max(height(t.left), height(t.right));

        // Get balance factor
        int balance = getBalance(t);

        // ✅ Rotation cases
        // Case 1: Left-Left
        if (balance > 1 && x.compareTo(t.left.data) < 0) {
            return rotateRight(t);
        }

        // Case 2: Right-Right
        if (balance < -1 && x.compareTo(t.right.data) > 0) {
            return rotateLeft(t);
        }

        // Case 3: Left-Right
        if (balance > 1 && x.compareTo(t.left.data) > 0) {
            t.left = rotateLeft(t.left);
            return rotateRight(t);
        }

        // Case 4: Right-Left
        if (balance < -1 && x.compareTo(t.right.data) < 0) {
            t.right = rotateRight(t.right);
            return rotateLeft(t);
        }

        return t; // Return unchanged node
    }

    // ✅ Helper: Get height
    private int height(AVLNode<T> node) {
        return (node == null) ? -1 : node.height;
    }

    // ✅ Helper: Get balance factor
    private int getBalance(AVLNode<T> node) {
        if (node == null) return 0;
        return height(node.left) - height(node.right);
    }

    // ✅ Rotations
    private AVLNode<T> rotateRight(AVLNode<T> y) {
        AVLNode<T> x = y.left;
        AVLNode<T> T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));

        return x; // New root
    }

    private AVLNode<T> rotateLeft(AVLNode<T> x) {
        AVLNode<T> y = x.right;
        AVLNode<T> T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y; // New root
    }

    // ✅ Traversals
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(AVLNode<T> node) {
        if (node != null) {
            inOrder(node.left);
            System.out.print(node.data + " ");
            inOrder(node.right);
        }
    }

    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(AVLNode<T> node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrder(node.left);
            preOrder(node.right);
        }
    }

    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(AVLNode<T> node) {
        if (node != null) {
            postOrder(node.left);
            postOrder(node.right);
            System.out.print(node.data + " ");
        }
    }
}