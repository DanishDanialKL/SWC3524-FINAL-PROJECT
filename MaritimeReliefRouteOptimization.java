import java.util.*;

public class MaritimeReliefRouteOptimization {

    // Distance Matrix (Adjacency Matrix)
    static int[][] distanceMatrix = {
        {0, 15, 25, 35},
        {15, 0, 30, 28},
        {25, 30, 0, 20},
        {35, 28, 20, 0}
    };

    // Names of locations
    static String[] locations = {"Port A", "Port B", "Relief Center C", "Relief Center D"};

    // -------------------------------------------------------------
    // DIVIDE AND CONQUER TSP
    // -------------------------------------------------------------
    public static String divideAndConquerTSP(int[][] dist) {
        int n = dist.length;
        boolean[] visited = new boolean[n];
        visited[0] = true; // Start at Port A

        StringBuilder finalPath = new StringBuilder(locations[0]);
        StringBuilder recursivePath = new StringBuilder();

        int totalCost = divideAndConquerHelper(
            0, visited, 0, dist, n, recursivePath
        );

        finalPath.append(recursivePath.toString());
        finalPath.append(" -> ").append(locations[0]);

        return "Divide & Conquer TSP Route: " + finalPath +
               " | Total Distance: " + totalCost + " nm";
    }

    // Recursive helper method
    private static int divideAndConquerHelper(int pos, boolean[] visited,
                                              int currentCost, int[][] dist,
                                              int n, StringBuilder path) {

        // If all locations visited
        if (allVisited(visited)) {
            path.append(" -> ").append(locations[0]);
            return currentCost + dist[pos][0];
        }

        int minCost = Integer.MAX_VALUE;
        String bestPathExtension = "";

        // Try all unvisited cities
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {

                visited[i] = true;

                // Build path extension
                StringBuilder branchPath = new StringBuilder();
                branchPath.append(" -> ").append(locations[i]);

                // Build deeper path recursively
                StringBuilder deeper = new StringBuilder();
                int cost = divideAndConquerHelper(
                    i, visited, currentCost + dist[pos][i],
                    dist, n, deeper
                );

                if (cost < minCost) {
                    minCost = cost;
                    bestPathExtension = branchPath.toString() + deeper.toString();
                }

                visited[i] = false; // backtrack
            }
        }

        path.append(bestPathExtension);
        return minCost;
    }

    // Check if all cities visited
    private static boolean allVisited(boolean[] visited) {
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }

    // -------------------------------------------------------------
    // MAIN METHOD (Test Output)
    // -------------------------------------------------------------
    public static void main(String[] args) {
        System.out.println(divideAndConquerTSP(distanceMatrix));
    }
}
