// Online Java Compiler (Editor)
// Write and run Java online using this editor.

class TreeNode {
     int data;
     TreeNode left;
     TreeNode right;

     TreeNode(int val) {
        this.data = val;
     }
}

class Main {

    private static void preorder(TreeNode root) {
        TreeNode node = root;
        if (node !=null) {
            System.out.println(node.data);
            preorder(node.left);
            preorder(node.right);
        }
    }

    private static TreeNode removeK(TreeNode node, int sum, int k) {
        if (node == null) return null;

        node.left = removeK(node.left, sum + node.data, k);
        node.right = removeK(node.right, sum + node.data, k);

        if (node.left == null && node.right == null && sum + node.data < k) node = null;

        return node;
    }
    
    public static void main(String[] args) {
        TreeNode node = new TreeNode(1);
        node.left = new TreeNode(2);
        node.left.left = new TreeNode(3);
        node.left.left.left = new TreeNode(1);
        node.right = new TreeNode(8);
        int k = 8;
        preorder(removeK(node, 0, k)); // 1 8
        
    }
}
