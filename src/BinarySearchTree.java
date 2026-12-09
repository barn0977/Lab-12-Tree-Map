public class BinarySearchTree {
    Node root;

    public BinarySearchTree() {
        root = null;
    }

    public BinarySearchTree(int[] num) {
        for (int i = 0; i < num.length; i++) {
            insert(num[i]);
        }
    }

    // Insertion operation
    public void insert(int key) {
        root = insertRec(root, key);
    }

    public Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }

        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);

        return root;
    }

    // Deletion operation
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    public Node deleteRec(Node root, int key) {
        if (root == null)
            return root;

        if (key < root.key)
            root.left = deleteRec(root.left, key);
        else if (key > root.key)
            root.right = deleteRec(root.right, key);
        else {
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            root.key = minValue(root.right);

            root.right = deleteRec(root.right, root.key);
        }

        return root;
    }

    public int minValue(Node root) {
        int minv = root.key;
        while (root.left != null) {
            minv = root.left.key;
            root = root.left;
        }
        return minv;
    }

    // Search operation
    public boolean search(int key) {
        return searchRec(root, key);
    }

    public boolean searchRec(Node root, int key) {
        if (root == null)
            return false;
        if (root.key == key)
            return true;
        if (root.key < key)
            return searchRec(root.right, key);
        return searchRec(root.left, key);
    }

    public int nodeCount(int key) {
        return nodeCountRec(root, key);
    }

    public int nodeCountRec(Node root, int key) {
        if (root == null) {
            return 0;
        }
        if (root.key == key) {
            return 1;
        }
        if (key < root.key) {
            return 1 + nodeCountRec(root.left, key);
        }
        return 1 + nodeCountRec(root.right, key);
    }

    public double avgnumberNodes(int[] num) {
        int totalNodes = 0;

        for (int i = 0; i < num.length; i++) {
            totalNodes += nodeCount(num[i]);
        }
        return (double) totalNodes / num.length;
    }

    // Inorder traversal
    public void inorder() {
        inorderRec(root);
        System.out.println("\n");
    }

    public void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }

    // Preorder traversal
    public void preorder() {
        preorderRec(root);
        System.out.println("\n");

    }

    public void preorderRec(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    // Postorder traversal
    public void postorder() {
        postorderRec(root);
        System.out.println("\n");
    }

    public void postorderRec(Node root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.print(root.key + " ");
        }
    }

    public int treeHeight() {
        return heightRec(root);
    }

    public int heightRec(Node root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = heightRec(root.left);
        int rightHeight = heightRec(root.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }
}


