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
        displayInorder(rootNode);
        System.out.println();
    }

    public void displayInorder(Node node){
        if(node == null){
            return;
        }
        displayInorder(node.left);
        System.out.print(node.value + " ");
        displayInorder(node.right);
    }

    public void displayPreorder(){
        displayPreorder(rootNode);
        System.out.println();
    }

    public void displayPreorder(Node node){
        if(node == null){
            return;
        }
        System.out.print(node.value + " ");
        displayPreorder(node.left);
        displayPreorder(node.right);
    }

    public void displayPostorder(){
        displayPostorder(rootNode);
        System.out.println();
    }

    public void displayPostorder(Node node){
        if(node == null){
            return;
        }
        displayPostorder(node.left);
        displayPostorder(node.right);
        System.out.print(node.value + " ");
    }

    public void deleteNode(int value){
        DeleteNodeReturn delNodeRet = deleteNode(value, this.rootNode);
        if(delNodeRet.isTarget == true) {
            this.rootNode = delNodeRet.updateNode;
        }
        
    }

    public DeleteNodeReturn deleteNode(int targetValue, Node node) {
        if(node == null) {
            return new DeleteNodeReturn(false, null);
        } 
        if(node.value == targetValue) {
            if(node.getNodeType() == NodeType.LEAF) {
                return new DeleteNodeReturn(true, null);
            } else if(node.getNodeType() == NodeType.LEFT_SKEWED) {
                return new DeleteNodeReturn(true, node.left);
            } else if(node.getNodeType() == NodeType.RIGHT_SKEWED) {
                return new DeleteNodeReturn(true, node.right);
            } else {
                // if(node.right == null){
                //     return new DeleteNodeReturn(false, null);
                // }
                // find the node to replace from right subtree - smallest element(left most)
                if(node.right.left == null) {
                    node.right.left = node.left; //smallest element is immediately found
                    return new DeleteNodeReturn(true, node.right);
                } else {
                    Node tempNode = node.right;
                    if(tempNode.left.left == null) {
                        int value = tempNode.left.value;
                        tempNode.left = tempNode.left.right;
                        Node newNode = new Node(value, node.left, node.right);
                        return new DeleteNodeReturn(true, newNode);
                    } else {
                        while(tempNode.left.left != null) {
                            tempNode = tempNode.left;
                        } 
                        int value = tempNode.left.value;
                        tempNode.left = tempNode.left.right;
                        Node newNode = new Node(value, node.left, node.right);
                        return new DeleteNodeReturn(true, newNode);
                    } 
                }
                
            }
        }
        //left subtree
        DeleteNodeReturn delNodeRet = deleteNode(targetValue, node.left);
        if(delNodeRet.isTarget == true) {
            node.left = delNodeRet.updateNode;
        } else {
            //right subtree 
            delNodeRet = deleteNode(targetValue, node.right);
            if(delNodeRet.isTarget == true) {
                node.right = delNodeRet.updateNode;
            }
        }
        return new DeleteNodeReturn(false, null);
    }

    class DeleteNodeReturn {
        boolean isTarget;
        Node updateNode;

        DeleteNodeReturn(boolean isTarget, Node updateNode){
            this.isTarget = isTarget;
            this.updateNode = updateNode;
        }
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
    NodeType getNodeType() {
        if(this.left == null && this.right == null) {
            return NodeType.LEAF;
        } else if(this.left != null && this.right == null) {
            return NodeType.LEFT_SKEWED;
        } else if(this.left == null && this.right != null) {
            return NodeType.RIGHT_SKEWED;
        } else {
            return NodeType.TWO_CHILDREN;
        }
    }
}

enum NodeType {
    LEAF,
    RIGHT_SKEWED,
    LEFT_SKEWED, 
    TWO_CHILDREN
}

public class   {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insertElement(5);
        bst.insertElement(7);
        bst.insertElement(0);
        bst.insertElement(9);
        bst.insertElement(6);
        bst.displayInorder();
        bst.displayPreorder();
        bst.displayPostorder();
        bst.deleteNode(7);
        bst.displayInorder();
    }
}
 

