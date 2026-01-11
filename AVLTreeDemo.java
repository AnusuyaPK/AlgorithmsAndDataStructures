import java.util.Scanner;

class TreeNode {
    int value;
    TreeNode left, right;
    int height;

    TreeNode(int val) {
        this.value = val;
        this.left = null;
        this.right = null;
        this.height = 1; // New node has height 1
    }
}

class AVLTree {
    private TreeNode root;

    // Get height of a node
    private int getHeight(TreeNode node) {
        if (node == null) return 0;
        return node.height;
    }

    // Get balance factor
    private int getBalance(TreeNode node) {
        if (node == null) return 0;
        return getHeight(node.left) - getHeight(node.right);
    }

    // Right rotation (LL)
    private TreeNode rightRotate(TreeNode y) {
        TreeNode x = y.left;
        TreeNode T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

        return x;
    }

    // Left rotation (RR)
    private TreeNode leftRotate(TreeNode x) {
        TreeNode y = x.right;
        TreeNode T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

        return y;
    }

    // Insert a value
    public void insert(int val) {
        root = insertRecur(root, val);
    }

    private TreeNode insertRecur(TreeNode node, int val) {
        if (node == null) return new TreeNode(val);

        if (val < node.value) {
            node.left = insertRecur(node.left, val);
        } else if (val > node.value) {
            node.right = insertRecur(node.right, val);
        } else {
            return node; // duplicate values not allowed
        }

        // Update height
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

        // Get balance
        int balance = getBalance(node);

        // Balance cases
        if (balance > 1 && val < node.left.value) // LL
            return rightRotate(node);

        if (balance < -1 && val > node.right.value) // RR
            return leftRotate(node);

        if (balance > 1 && val > node.left.value) { // LR
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && val < node.right.value) { // RL
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Delete a value
    public void delete(int val) {
        root = deleteRecur(root, val);
    }

    private TreeNode deleteRecur(TreeNode node, int val) {
        if (node == null) return node;

        if (val < node.value) {
            node.left = deleteRecur(node.left, val);
        } else if (val > node.value) {
            node.right = deleteRecur(node.right, val);
        } else {
            // Node with one child or no child
            if (node.left == null || node.right == null) {
                TreeNode temp = (node.left != null) ? node.left : node.right;

                if (temp == null) { // no child
                    node = null;
                } else { // one child
                    node = temp;
                }
            } else {
                // Two children: Get inorder successor
                TreeNode temp = getSuccessor(node.right);
                node.value = temp.value;
                node.right = deleteRecur(node.right, temp.value);
            }
        }

        if (node == null) return node;

        // Update height
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));

        // Get balance
        int balance = getBalance(node);

        // Balance cases
        if (balance > 1 && getBalance(node.left) >= 0) // LL
            return rightRotate(node);

        if (balance > 1 && getBalance(node.left) < 0) { // LR
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && getBalance(node.right) <= 0) // RR
            return leftRotate(node);

        if (balance < -1 && getBalance(node.right) > 0) { // RL
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    // Find inorder successor (minimum in right subtree)
    private TreeNode getSuccessor(TreeNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // Visualize tree (like the Python version)
    public void visualize() {
        System.out.println("The AVL Tree is:");
        visHelper(root, 0, "Root: ");
    }

    private void visHelper(TreeNode node, int level, String prefix) {
        if (node != null) {
            System.out.println(" ".repeat(level * 2) + prefix + node.value);
            if (node.left != null || node.right != null) {
                visHelper(node.left, level + 1, "L-- ");
                visHelper(node.right, level + 1, "R-- ");
            }
        }
    }
}

public class AVLTreeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AVLTree avl = new AVLTree();

        while (true) {
            System.out.println("\nMENU:");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Visualize");
            System.out.println("4. Quit");

            System.out.print("Enter your choice: ");
            int c = sc.nextInt();

            switch (c) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int valInsert = sc.nextInt();
                    avl.insert(valInsert);
                    avl.visualize();
                    break;
                case 2:
                    System.out.print("Enter value to delete: ");
                    int valDelete = sc.nextInt();
                    avl.delete(valDelete);
                    avl.visualize();
                    break;
                case 3:
                    avl.visualize();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Enter valid choice");
            }
        }
    }
}
