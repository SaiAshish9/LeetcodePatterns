import java.util.*;
import java.util.stream.Collectors;

class TreeNode {
    int data;
    int empId;
    int managerId;
    List<TreeNode> children;

    TreeNode(int val, int managerId) {
        this.data = val;
        this.empId = val;
        this.managerId = managerId;
        children = new ArrayList<>();
    }
}

class Main {

    private static boolean checkATP(TreeNode node) {
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(node);
        List<List<Integer>> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            List<TreeNode> level = new ArrayList<>();
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode curr = queue.poll();
                level.add(curr);
                for (TreeNode child : curr.children) {
                    queue.offer(child);
                }
            }

            List<Integer> managerIds = new ArrayList<>();

            for (TreeNode emp: level) {
                if (managerIds.contains(emp.managerId)) {
                    return true;
                }
                managerIds.add(emp.managerId);
            }
            result.add(level.stream().map(x -> x.data).collect(Collectors.toList()));
        }

        for (List<Integer> item: result) {
            System.out.println(item);
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        TreeNode node = new TreeNode(0, 5);
        TreeNode node1 = new TreeNode(1, 6);
        TreeNode node2 = new TreeNode(2, 7);
        TreeNode node3 = new TreeNode(3, 6);
        TreeNode node4 = new TreeNode(4, 9);
        node.children = Arrays.asList(node1, node2, node3);
        node3.children = Arrays.asList(node4);
        System.out.println(checkATP(node));
    }
}
