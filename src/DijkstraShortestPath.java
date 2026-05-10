import java.util.*;

public class DijkstraShortestPath {

    static class Edge {
        String target;
        int weight;

        Edge(String target, int weight) {
            this.target = target;
            this.weight = weight;
        }
    }

    static Map<String, List<Edge>> graph = new HashMap<>();

    public static void main(String[] args) {
        buildGraph();
        dijkstra("Edinburgh");
    }

    static void buildGraph() {
        graph.put("Edinburgh", Arrays.asList(new Edge("Perth", 100)));
        graph.put("Perth", Arrays.asList(
                new Edge("Edinburgh", 100),
                new Edge("Dundee", 40)
        ));
        graph.put("Dundee", Arrays.asList(new Edge("Perth", 40)));
    }

    static void dijkstra(String start) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (String city : graph.keySet()) {
            distances.put(city, Integer.MAX_VALUE);
        }

        distances.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            for (Edge edge : graph.get(current)) {
                int newDist = distances.get(current) + edge.weight;

                if (newDist < distances.get(edge.target)) {
                    distances.put(edge.target, newDist);
                    previous.put(edge.target, current);
                    pq.add(edge.target);
                }
            }
        }

        System.out.println("Shortest distance to Dundee: " + distances.get("Dundee"));

        System.out.print("Path: ");
        String step = "Dundee";
        while (step != null) {
            System.out.print(step + " ");
            step = previous.get(step);
        }
    }
}