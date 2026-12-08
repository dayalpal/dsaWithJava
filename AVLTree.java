
public class AVLTree {

    static class AVL {

        // Node structure
        public class Node {

            private int value;
            private Node left;
            private Node right;
            private int height;

            public Node(int value) {
                this.value = value;
            }

            public int getValue() {
                return value;
            }
        }

        private Node root;

        public int height(Node node) {
            if (node == null) {
                return -1;
            }
            return node.height;
        }

        public boolean isEmpty() {
            return root == null;
        }

        // Insert in AVL Tree
        public void insert(int value) {
            root = insert(value, root);
        }

        private Node insert(int value, Node node) {

            if (node == null) {
                return new Node(value);
            }

            if (value < node.value) {
                node.left = insert(value, node.left);
            } else if (value > node.value) {
                node.right = insert(value, node.right);
            } else {
                // Duplicate values are not allowed in AVL Tree
                return node;
            }

            // Update the height of the ancestor node
            node.height = 1 + Math.max(height(node.left), height(node.right));

            // Get the balance factor
            int balance = getBalance(node);

            // If the node becomes unbalanced, then there are 4 cases
            // Left Left Case
            if (balance > 1 && value < node.left.value) {
                return rightRotate(node);
            }

            // Right Right Case
            if (balance < -1 && value > node.right.value) {
                return leftRotate(node);
            }

            // Left Right Case
            if (balance > 1 && value > node.left.value) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }

            // Right Left Case
            if (balance < -1 && value < node.right.value) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }

            // Return the (unchanged) node pointer
            return node;
        }

        public void getHeight(){
            System.out.println(height(root));
        }

        public void display() {
            display(root);
            System.out.println();
        }

        public void display(Node node) {
            if (node != null) {
                display(node.left);
                System.out.print(node.value + " ");
                display(node.right);
            }
        }

        public int getBalance(Node node) {
            if (node == null) {
                return 0;
            }
            return height(node.left) - height(node.right);
        }
        // Right rotate

        public Node rightRotate(Node y) {
            Node x = y.left;
            Node T2 = x.right;

            // Perform rotation
            x.right = y;
            y.left = T2;

            // Update heights
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;

            // Return the new root
            return x;
        }

        //left rotate
        public Node leftRotate(Node x) {
            Node y = x.right;
            Node T2 = y.left;

            // Perform rotation
            y.left = x;
            x.right = T2;

            // Update heights
            x.height = Math.max(height(x.left), height(x.right)) + 1;
            y.height = Math.max(height(y.left), height(y.right)) + 1;

            // Return the new root
            return y;
        }
    }

    public static void main(String[] args) {
        AVL tree = new AVL();

        // tree.insert(10);
        // tree.insert(20);
        // tree.insert(30);
        // tree.insert(40);
        // tree.insert(50);
        // tree.insert(25);
        // tree.display();
        for (int i = 0; i < 1000; i++) {
            tree.insert(i);
        }

       tree.getHeight();
    }
}
