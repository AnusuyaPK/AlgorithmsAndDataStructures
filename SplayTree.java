public class SplayTree {

    class Node {
        int key;
        Node left, right;
        Node(int key) { this.key = key; }
    }

    private Node root;

    int zigCount = 0;
    int zigZigCount = 0;
    int zigZagCount = 0;

    private Node rightRotate(Node node) {
        Node temp = node.left;
        node.left = temp.right;
        temp.right = node;
        return temp;
    }

    private Node leftRotate(Node node) {
        Node temp = node.right;
        node.right = temp.left;
        temp.left = node;
        return temp;
    }

    private Node splay(Node root, int key) {
        if (root == null || root.key == key) return root;

        if (key < root.key) {
            if (root.left == null) return root;

            if (key < root.left.key) {
                zigZigCount++;
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root);
            } else if (key > root.left.key) {
                zigZagCount++;
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null) {
                    root.left = leftRotate(root.left);
                }
            }

            if (root.left == null) return root;
            zigCount++;
            return rightRotate(root);
        } else {
            if (root.right == null) return root;

            if (key < root.right.key) {
                zigZagCount++;
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null) {
                    root.right = rightRotate(root.right);
                }
            } else if (key > root.right.key) {
                zigZigCount++;
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root);
            }

            if (root.right == null) return root;
            zigCount++;
            return leftRotate(root);
        }
    }

    public void insert(int key) {
        zigCount = zigZagCount = zigZigCount = 0;

        if (root == null) {
            root = new Node(key);
        } else {
            root = splay(root, key);
            if (root.key != key) {
                Node newNode = new Node(key);
                if (key < root.key) {
                    newNode.right = root;
                    newNode.left = root.left;
                    root.left = null;
                } else {
                    newNode.left = root;
                    newNode.right = root.right;
                    root.right = null;
                }
                root = newNode;
            }
        }

        System.out.println("Inserted: " + key);
        System.out.println("Zig rotations : " + zigCount);
        System.out.println("Zig-Zig       : " + zigZigCount);
        System.out.println("Zig-Zag       : " + zigZagCount);
        System.out.println();
    }

    public static void main(String[] args) {
        SplayTree tree = new SplayTree();
        tree.insert(1);
        tree.insert(20);
        tree.insert(3);
        tree.insert(10);
        tree.insert(6);
        tree.insert(5);
        tree.insert(0);
        tree.insert(21);
        tree.insert(2);
    }
}
