import java.util.*;

public class Graph {

    private Map<String, List<Edge>> graph;

    public Graph() {
        graph = new HashMap<>();
    }

    public void addPoint(String point) {

        graph.putIfAbsent(
            point,
            new ArrayList<>()
        );
    }

    public boolean containsPoint(String point) {

        return graph.containsKey(point);
    }

    public void addRoad(
        String point1,
        String point2,
        int distance
    ) {

        if (!containsPoint(point1) ||
            !containsPoint(point2)) {

            return;
        }

        graph.get(point1).add(
            new Edge(point2, distance)
        );

        graph.get(point2).add(
            new Edge(point1, distance)
        );
    }

    public void displayGraph() {

        System.out.println(
            "\n=== Road Network ==="
        );

        if (graph.isEmpty()) {

            System.out.println(
                "No collection points available."
            );

            return;
        }

        for (String point : graph.keySet()) {

            System.out.print(point + " -> ");

            List<Edge> edges =
                graph.get(point);

            if (edges.isEmpty()) {

                System.out.print("No roads");

            } else {

                for (Edge edge : edges) {

                    System.out.print(
                        edge.destination +
                        " (" +
                        edge.distance +
                        " km) "
                    );
                }
            }

            System.out.println();
        }
    }

    public void shortestPath(
        String start,
        String destination
    ) {

        if (!containsPoint(start) ||
            !containsPoint(destination)) {

            System.out.println(
                "\nInvalid collection point."
            );

            return;
        }

        Map<String, Integer> distance =
            new HashMap<>();

        Map<String, String> previous =
            new HashMap<>();

        for (String point : graph.keySet()) {

            distance.put(
                point,
                Integer.MAX_VALUE
            );

            previous.put(
                point,
                null
            );
        }

        distance.put(start, 0);

        PriorityQueue<String> pq =
            new PriorityQueue<>(
                Comparator.comparingInt(
                    distance::get
                )
            );

        pq.add(start);

        while (!pq.isEmpty()) {

            String current = pq.poll();

            for (Edge edge :
                graph.get(current)) {

                int newDistance =
                    distance.get(current)
                    + edge.distance;

                if (newDistance <
                    distance.get(edge.destination)) {

                    distance.put(
                        edge.destination,
                        newDistance
                    );

                    previous.put(
                        edge.destination,
                        current
                    );

                    pq.add(edge.destination);
                }
            }
        }

        if (distance.get(destination) ==
            Integer.MAX_VALUE) {

            System.out.println(
                "\nNo route found from " +
                start +
                " to " +
                destination
            );

            return;
        }

        LinkedList<String> path =
            new LinkedList<>();

        String current = destination;

        while (current != null) {

            path.addFirst(current);

            current =
                previous.get(current);
        }

        System.out.println(
            "\n=== Shortest Route ==="
        );

        System.out.println(
            "Route: " +
            String.join(" -> ", path)
        );

        System.out.println(
            "Total Distance: " +
            distance.get(destination) +
            " km"
        );
    }
}