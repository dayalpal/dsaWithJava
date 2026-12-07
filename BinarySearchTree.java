
public class BinarySearchTree1 {

    static class BST {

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

        // Insert in BST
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
            }

            node.height = Math.max(
                    height(node.left),
                    height(node.right)
            ) + 1;

            return node;
        }

        // Populate BST
        public void populate(int[] nums) {
            for (int num : nums) {
                insert(num);
            }
        }

        // Check whether BST is balanced
        public boolean isBalanced() {
            return isBalanced(root);
        }

        private boolean isBalanced(Node node) {

            if (node == null) {
                return true;
            }

            return Math.abs(
                    height(node.left) - height(node.right)
            ) <= 1
                    && isBalanced(node.left)
                    && isBalanced(node.right);
        }

        // Display BST
        public void display() {
            display(root, "Root Node: ");
        }

        private void display(Node node, String details) {

            if (node == null) {
                return;
            }

            System.out.println(details + node.getValue());

            display(node.left,
                    "Left child of " + node.getValue() + " : ");

            display(node.right,
                    "Right child of " + node.getValue() + " : ");
        }

        /*
Preorder taravarsel for a Binary Search Tree
Node-- Left -- Right
         */
        public void preOrder() {
            preOrder(root);
        }

        private void preOrder(Node node) {
            if (node == null) {
                return;
            }
            System.out.println(node.value + " ");
            preOrder(node.left);
            preOrder(node.right);
        }


        /*
        InOrder travarsal for a binary search tree 

        ** We can use in oredr travarsel to sort the binary tree
         */
        public void inOrder() {
           inOrder(root);
        }

        private void inOrder(Node node) {
            if (node == null) {
                return;
            }
            inOrder(node.left);
            System.out.println(node.value + " ");
            inOrder(node.right);

        }

        /*
        PostOrder travarsal for a binary search tree
         */
        public void postOrder() {
            postOrder(root);
        }

        private void postOrder(Node node) {
            if (node == null) {
                return;
            }

            postOrder(node.left);
            postOrder(node.right);
            System.out.println(node.value + " ");

        }
    }

    // Main method
    public static void main(String[] args) {

        BST bst = new BST();

        int[] nums = {8,6,4,9,3,12,7,1,2};

        bst.populate(nums);

        System.out.println(
                "Is the tree balanced? " + bst.isBalanced()
        );

        bst.display();
        System.out.println("Pre Order");
        bst.preOrder();
        System.out.println("Post Order");
        bst.postOrder();
        System.out.println("In Order");
        bst.inOrder();
    }

}
