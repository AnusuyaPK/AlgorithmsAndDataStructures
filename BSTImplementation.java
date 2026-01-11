import java.util.*;

class BinarySearchTree {
    Node rootNode;

    public void insertElement(int value) {
        insertElementHelper(rootNode, value);
    }
    
    public void insertElementHelper(Node node, int value){
        if(node == null){
            rootNode = new Node(value, null, null);
            return;
        }
        if(value < node.value){
            if(node.left == null) {
                node.left = new Node(value, null, null);
                return;
            }
            insertElementHelper(node.left, value);
        } else if(value > node.value) {
            if(node.right == null) {
                node.right = new Node(value, null, null);
                return;
            }
            insertElementHelper(node.right, value);
        } else {
            System.out.println("Duplicates not allowed. try again.");
        }
    }

    public void displayInorder(){
        displayInorderHelper(rootNode);
        System.out.println();
    }

    private void displayInorderHelper(Node node){
        if(node == null){
            return;
        }
        displayInorderHelper(node.left);
        System.out.print(node.value + " ");
        displayInorderHelper(node.right);
    }

    public void displayPreorder(){
        displayPreorderHelper(rootNode);
        System.out.println();
    }

    private void displayPreorderHelper(Node node){
        if(node == null){
            return;
        }
        System.out.print(node.value + " ");
        displayPreorderHelper(node.left);
        displayPreorderHelper(node.right);
    }

    public void displayPostorder(){
        displayPostorderHelper(rootNode);
        System.out.println();
    }

    public void displayPostorderHelper(Node node){
        if(node == null){
            return;
        }
        displayPostorderHelper(node.left);
        displayPostorderHelper(node.right);
        System.out.print(node.value + " ");
    }

    public void delete(int value) {
        this.rootNode = deleteRecur(this.rootNode, value);
    }

    private Node deleteRecur(Node node, int val) {
        if (node == null) return null;

        if (val < node.value) {
            node.left = deleteRecur(node.left, val);
        } else if (val > node.value) {
            node.right = deleteRecur(node.right, val);
        } else {
            // Case 1: No child
            if (node.left == null && node.right == null) {
                return null;
            }
            // Case 2: One child
            else if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }
            // Case 3: Two children
            else {
                Node successor = getSuccessor(node.right);
                node.value = successor.value;
                node.right = deleteRecur(node.right, successor.value);
            }
        }
        return node;
    }

    private Node getSuccessor(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

}

class Node {
    int value;
    Node left;
    Node right;
    Node(int value, Node left, Node right){
        this.value = value;
        this.left = left;
        this.right = right;
    }
}

public class BSTImplementation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree(); 

        while (true) {
            System.out.println("\nMENU:");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Preorder");
            System.out.println("4. Postorder");
            System.out.println("5. Inorder");
            System.out.println("6. Quit");

            System.out.print("Enter your choice: ");
            int c = sc.nextInt();

            switch (c) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    int valInsert = sc.nextInt();
                    bst.insertElement(valInsert);
                    break;
                case 2:
                    System.out.print("Enter value to delete: ");
                    int valDelete = sc.nextInt();
                    bst.delete(valDelete);
                    break;
                case 3:
                    System.out.print("Preorder traversal: ");
                    bst.displayPreorder(); // Implement preorder in BST class
                    break;
                case 4:
                    System.out.print("Postorder traversal: ");
                    bst.displayPostorder(); // Implement postorder in BST class
                    break;
                case 5:
                    System.out.print("Inorder traversal: ");
                    bst.displayInorder();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return; // quit
                default:
                    System.out.println("Enter a valid choice");
                    break;
            }
        }
    }
}
 



