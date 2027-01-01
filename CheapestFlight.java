
import java.util.*;

class Node {
    int data;
    Map<Node, Integer> neighbors;

    public Node(int val) {
        this.data = val;
        this.neighbors = new HashMap<>();
    }
}

class Route {
    Node src;
    Node dest;
    int cost;
    int stops;
    List<Integer> path;

    Route(Node src, Node dest, int cost, int stops, List<Integer> path) {
        this.src = src;
        this.dest = dest;
        this.cost = cost;
        this.stops = stops;
        this.path = path;
    }
}

class Main {

    private static int bfs(Node src, List<Integer> result, Node dest, int k) {

        PriorityQueue<Route> queue =
            new PriorityQueue<>((a, b) -> Integer.compare(a.cost, b.cost));

        queue.add(new Route(
            src, src, 0, 0, new ArrayList<>(List.of(src.data))
        ));

        while (!queue.isEmpty()) {
            Route curr = queue.poll();
            Node destination = curr.dest;

            if (destination == dest) {
                result.addAll(curr.path);
                return curr.cost;
            }

            if (curr.stops == k + 1) {
                continue;
            }

            for (Map.Entry<Node, Integer> entry :
                    destination.neighbors.entrySet()) {

                Node neighbor = entry.getKey();
                int cost = entry.getValue();

                List<Integer> newPath = new ArrayList<>(curr.path);
                newPath.add(neighbor.data);

                queue.add(new Route(
                    destination,
                    neighbor,
                    curr.cost + cost,
                    curr.stops + 1,
                    newPath
                ));
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int k = 2;

        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);

        node1.neighbors.put(node2, 100);
        node2.neighbors.put(node3, 200);
        node2.neighbors.put(node4, 300);
        node3.neighbors.put(node4, 400);
        node4.neighbors.put(node1, 500);

        List<Integer> result = new ArrayList<>();

        System.out.println(bfs(node1, result, node4, k));
        System.out.println(result);
    }
}
