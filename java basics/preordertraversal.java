import java.util.Scanner;

class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class preordertraversal {
    // Insert values into a Binary Search Tree
    static TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.data) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    // Recursive Pre-order Traversal: Root -> Left -> Right
    static void preOrder(TreeNode root, StringBuilder sb) {
        if (root == null) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(root.data);
        preOrder(root.left, sb);
        preOrder(root.right, sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter comma-separated integers (e.g., 7, 6, 2, 9, 5, 1):");
        String[] parts = sc.nextLine().split(",");

        TreeNode root = null;
        for (String part : parts) {
            root = insert(root, Integer.parseInt(part.trim()));
        }

        StringBuilder result = new StringBuilder();
        preOrder(root, result);
        System.out.println("Output: " + result.toString());
        sc.close();
    }
}