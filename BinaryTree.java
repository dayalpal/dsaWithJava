
import java.util.Scanner;

class BinaryTree {
// This is a constructor

    public BinaryTree() {

    }

    private static class Node {

        int value;
        Node left;
        Node right;
// This is a constructor

        public Node(int value) {
            this.value = value;
        }
    }
// Here we create the root node 
    private Node root;

// insert elements in a BINARY TREE
    public void populate(Scanner scanner) {
        System.out.println("Enter a root node value : ");
        int value = scanner.nextInt();
        root = new Node(value);
        populate(scanner, root);
    }

    public void populate(Scanner scanner, Node node) {
        System.out.println("Do you want to enter left of " + node.value);
        boolean left = scanner.nextBoolean();
        if (left) {
            System.out.println("Enter the value of the left of : " + node.value);
            int value = scanner.nextInt();
            node.left = new Node(value);
            populate(scanner, node.left);
        }

        System.out.println("Do you want to enter right of " + node.value);
        boolean right = scanner.nextBoolean();
        if (right) {
            System.out.println("Enter the value of the right of : " + node.value);
            int value = scanner.nextInt();
            node.right = new Node(value);
            populate(scanner, node.right);
        }
    }

    public void display() {
        System.out.println("The tree is here : ");
        if (root == null) {
            System.out.println("(empty)");
            return;
        }

        System.out.println(root.value);
        displayChildren(root, "");
    }

    private void displayChildren(Node node, String prefix) {
        boolean hasLeft = node.left != null;
        boolean hasRight = node.right != null;

        if (hasLeft) {
            displayBranch(node.left, prefix, "L", !hasRight);
        }
        if (hasRight) {
            displayBranch(node.right, prefix, "R", true);
        }
    }

    private void displayBranch(Node node, String prefix, String side, boolean isLast) {
        System.out.println(prefix + (isLast ? "`-- " : "|-- ") + side + ": " + node.value);
        displayChildren(node, prefix + (isLast ? "    " : "|   "));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BinaryTree tree = new BinaryTree();
        tree.populate(scanner);
        tree.display();

    }
}
