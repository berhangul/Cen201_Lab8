import java.util.Scanner;

public class BinarySearchTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insert(Node node, int value) {
        // TODO 1: Check whether node is null. If it is, create a new node.
        if (node == null) {
            return new Node(value);
        }

        // TODO 2: If value is smaller than node.data, recursively insert into the left subtree.
        if (value < node.data) {
            node.left = insert(node.left, value);
        }
        // TODO 3: If value is greater than node.data, recursively insert into the right subtree.
        else if (value > node.data) {
            node.right = insert(node.right, value);
        }

        // TODO 4: Return node.
        return node;
    }

    public static Node findMin(Node node) {
        if (node == null) {
            return null;
        }

        // Continue moving to the left child while a left child exists.
        while (node.left != null) {
            node = node.left;
        }

        // Return the smallest node.
        return node;
    }

    public static Node delete(Node node, int value) {
        // TODO 7: If node is null, return null.
        if (node == null) {
            return null;
        }

        // TODO 8: Search for the value to be deleted.
        if (value < node.data) {
            node.left = delete(node.left, value);
        } else if (value > node.data) {
            node.right = delete(node.right, value);
        } else {
            // value == node.data: düğüm bulundu

            // CASE 1: Yaprak düğüm (çocuğu yok)
            if (node.left == null && node.right == null) {
                return null;
            }

            // CASE 2: Tek çocuklu düğüm
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            // CASE 3: İki çocuklu düğüm (inorder successor ile)
            Node successor = findMin(node.right);
            node.data = successor.data;
            node.right = delete(node.right, successor.data);
        }

        // TODO 13: Return root/node.
        return node;
    }

    public static void inorder(Node root) {
        // TODO 16: Check whether root is null.
        if (root == null) {
            return;
        }

        // TODO 17: Traverse the left subtree.
        inorder(root.left);

        // TODO 18: Print root.data.
        System.out.print(root.data + " ");

        // TODO 19: Traverse the right subtree.
        inorder(root.right);
    }

    public static void preorder(Node root) {
        // TODO 20: Check whether root is null.
        if (root == null) {
            return;
        }

        // TODO 21: Print root.data.
        System.out.print(root.data + " ");

        // TODO 22: Traverse the left subtree.
        preorder(root.left);

        // TODO 23: Traverse the right subtree.
        preorder(root.right);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Node root = null;

        // Read number of elements
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        // Insert elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            int value = input.nextInt();

            // Insert value into the BST.
            root = insert(root, value);
        }

        // Display initial tree with inorder and preorder
        System.out.println("\nInitial BST:");

        System.out.print("Inorder: ");
        inorder(root);

        System.out.print("\nPreorder: ");
        preorder(root);

        // Case 1: Delete a leaf node (20)
        System.out.print("\n\nEnter a leaf node to delete: ");
        int leafValue = input.nextInt();

        // TODO 25: Delete the leaf node.
        root = delete(root, leafValue);

        System.out.println("After deleting the leaf node:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 2: Delete a node with one child (60)
        System.out.print("\n\nEnter a node with one child to delete: ");
        int oneChildValue = input.nextInt();

        // Delete the node with one child.
        root = delete(root, oneChildValue);

        System.out.println("After deleting the node with one child:");
        System.out.print("Inorder: ");
        inorder(root);

        // Case 3: Delete a node with two children (70)
        System.out.print("\n\nEnter a node with two children to delete: ");
        int twoChildrenValue = input.nextInt();

        // Delete the node with two children.
        root = delete(root, twoChildrenValue);

        System.out.println("After deleting the node with two children:");
        System.out.print("Inorder: ");
        inorder(root);

        // Display final tree
        System.out.println("\n\nFinal BST:");

        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();

        input.close();
    }
}