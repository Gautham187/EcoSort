import java.util.*;

public class EcoSort {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<WastePoint> wastePoints =
        new ArrayList<>();

    static Graph graph = new Graph();

    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();

            choice = readInt(
                "Enter your choice: "
            );

            switch (choice) {

                case 1:
                    addCollectionPoint();
                    break;

                case 2:
                    updateWasteLevel();
                    break;

                case 3:
                    viewCollectionPoints();
                    break;

                case 4:
                    viewCollectionPriority();
                    break;

                case 5:
                    addRoad();
                    break;

                case 6:
                    graph.displayGraph();
                    break;

                case 7:
                    findShortestRoute();
                    break;

                case 8:
                    generateCollectionPlan();
                    break;

                case 9:

                    System.out.println(
                        "\nThank you for using EcoSort!"
                    );

                    break;

                default:

                    System.out.println(
                        "\nInvalid choice. Please try again."
                    );
            }

        } while (choice != 9);

        scanner.close();
    }

    // =========================================
    // MENU
    // =========================================

    static void displayMenu() {

        System.out.println(
            "\n========================================"
        );

        System.out.println(
            "       EcoSort Smart Waste System"
        );

        System.out.println(
            "========================================"
        );

        System.out.println(
            "1. Add Collection Point"
        );

        System.out.println(
            "2. Update Waste Level"
        );

        System.out.println(
            "3. View All Collection Points"
        );

        System.out.println(
            "4. View Collection Priority"
        );

        System.out.println(
            "5. Add Road"
        );

        System.out.println(
            "6. View Road Network"
        );

        System.out.println(
            "7. Find Shortest Route"
        );

        System.out.println(
            "8. Generate Collection Plan"
        );

        System.out.println(
            "9. Exit"
        );

        System.out.println(
            "========================================"
        );
    }

    // =========================================
    // ADD COLLECTION POINT
    // =========================================

    static void addCollectionPoint() {

        System.out.println(
            "\n=== Add Collection Point ==="
        );

        System.out.print(
            "Enter point name: "
        );

        String name =
            scanner.nextLine().trim();

        if (name.isEmpty()) {

            System.out.println(
                "Point name cannot be empty."
            );

            return;
        }

        if (graph.containsPoint(name)) {

            System.out.println(
                "This collection point already exists."
            );

            return;
        }

        int wasteLevel =
            readWasteLevel();

        WastePoint point =
            new WastePoint(
                name,
                wasteLevel
            );

        wastePoints.add(point);

        graph.addPoint(name);

        System.out.println(
            "\nCollection point added successfully!"
        );

        point.displayInfo();
    }

    // =========================================
    // UPDATE WASTE LEVEL
    // =========================================

    static void updateWasteLevel() {

        System.out.println(
            "\n=== Update Waste Level ==="
        );

        if (wastePoints.isEmpty()) {

            System.out.println(
                "No collection points available."
            );

            return;
        }

        System.out.print(
            "Enter point name: "
        );

        String name =
            scanner.nextLine().trim();

        WastePoint point =
            findPoint(name);

        if (point == null) {

            System.out.println(
                "Collection point not found."
            );

            return;
        }

        int newLevel =
            readWasteLevel();

        point.updateWasteLevel(
            newLevel
        );

        System.out.println(
            "\nWaste level updated successfully!"
        );

        point.displayInfo();
    }

    // =========================================
    // VIEW COLLECTION POINTS
    // =========================================

    static void viewCollectionPoints() {

        System.out.println(
            "\n=== Collection Points ==="
        );

        if (wastePoints.isEmpty()) {

            System.out.println(
                "No collection points available."
            );

            return;
        }

        for (
            WastePoint point :
            wastePoints
        ) {

            point.displayInfo();
        }
    }

    // =========================================
    // VIEW PRIORITY
    // =========================================

    static void viewCollectionPriority() {

        System.out.println(
            "\n=== Collection Priority ==="
        );

        if (wastePoints.isEmpty()) {

            System.out.println(
                "No collection points available."
            );

            return;
        }

        WastePriorityQueue priorityQueue =
            new WastePriorityQueue();

        for (
            WastePoint point :
            wastePoints
        ) {

            priorityQueue.addWastePoint(
                point
            );
        }

        int position = 1;

        WastePoint point;

        while (
            (point =
                priorityQueue.getNextWastePoint())
            != null
        ) {

            System.out.println(
                position +
                ". " +
                point.getPointId() +
                " - " +
                point.getWasteLevel() +
                "% - " +
                point.getPriority()
            );

            position++;
        }
    }

    // =========================================
    // ADD ROAD
    // =========================================

    static void addRoad() {

        System.out.println(
            "\n=== Add Road ==="
        );

        if (wastePoints.size() < 2) {

            System.out.println(
                "You need at least 2 collection " +
                "points to add a road."
            );

            return;
        }

        System.out.print(
            "Enter first point: "
        );

        String point1 =
            scanner.nextLine().trim();

        System.out.print(
            "Enter second point: "
        );

        String point2 =
            scanner.nextLine().trim();

        if (!graph.containsPoint(point1) ||
            !graph.containsPoint(point2)) {

            System.out.println(
                "One or both points do not exist."
            );

            return;
        }

        if (point1.equals(point2)) {

            System.out.println(
                "A point cannot connect to itself."
            );

            return;
        }

        int distance = readPositiveInt(
            "Enter distance (km): "
        );

        graph.addRoad(
            point1,
            point2,
            distance
        );

        System.out.println(
            "\nRoad added successfully!"
        );
    }

    // =========================================
    // FIND SHORTEST ROUTE
    // =========================================

    static void findShortestRoute() {

        System.out.println(
            "\n=== Find Shortest Route ==="
        );

        if (wastePoints.size() < 2) {

            System.out.println(
                "You need at least 2 collection " +
                "points."
            );

            return;
        }

        System.out.print(
            "Enter starting point: "
        );

        String start =
            scanner.nextLine().trim();

        System.out.print(
            "Enter destination point: "
        );

        String destination =
            scanner.nextLine().trim();

        graph.shortestPath(
            start,
            destination
        );
    }

    // =========================================
    // GENERATE COLLECTION PLAN
    // =========================================

    static void generateCollectionPlan() {

        System.out.println(
            "\n=== Smart Collection Plan ==="
        );

        if (wastePoints.isEmpty()) {

            System.out.println(
                "No collection points available."
            );

            return;
        }

        WastePriorityQueue priorityQueue =
            new WastePriorityQueue();

        for (
            WastePoint point :
            wastePoints
        ) {

            priorityQueue.addWastePoint(
                point
            );
        }

        System.out.println(
            "\nRecommended collection order:"
        );

        int position = 1;

        WastePoint point;

        while (
            (point =
                priorityQueue.getNextWastePoint())
            != null
        ) {

            System.out.println(
                position +
                ". " +
                point.getPointId() +
                " - " +
                point.getWasteLevel() +
                "% - " +
                point.getPriority()
            );

            position++;
        }

        System.out.println(
            "\nPriority is based on waste level."
        );

        System.out.println(
            "Use option 7 to find the shortest " +
            "route between two points."
        );
    }

    // =========================================
    // FIND POINT
    // =========================================

    static WastePoint findPoint(
        String name
    ) {

        for (
            WastePoint point :
            wastePoints
        ) {

            if (
                point.getPointId()
                    .equalsIgnoreCase(name)
            ) {

                return point;
            }
        }

        return null;
    }

    // =========================================
    // READ WASTE LEVEL
    // =========================================

    static int readWasteLevel() {

        int level;

        while (true) {

            level = readInt(
                "Enter waste level (0-100): "
            );

            if (
                level >= 0 &&
                level <= 100
            ) {

                System.out.println(
                    "Waste level entered: " +
                    level +
                    "%"
                );

                return level;
            }

            System.out.println(
                "Please enter a value " +
                "between 0 and 100."
            );
        }
    }

    // =========================================
    // READ INTEGER
    // =========================================

    static int readInt(
        String message
    ) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(
                    scanner.nextLine().trim()
                );

            } catch (
                NumberFormatException e
            ) {

                System.out.println(
                    "Please enter a valid number."
                );
            }
        }
    }

    // =========================================
    // READ POSITIVE INTEGER
    // =========================================

    static int readPositiveInt(
        String message
    ) {

        while (true) {

            int value =
                readInt(message);

            if (value > 0) {

                return value;
            }

            System.out.println(
                "Please enter a number greater than 0."
            );
        }
    }
}