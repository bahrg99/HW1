public class Assignment01Q05 {

    public static int findShortestPath(int[][] m, int i, int j) {
        int n = m.length; // number of places

        // dist[v] = fewest streets from i to v,
        // or -1 if no walker has reached v yet
        int[] dist = new int[n];
        for (int v = 0; v < n; v++) {
            dist[v] = -1;
        }
        dist[i] = 0; // the start is 0 streets away

        int round = 0;
        boolean foundNew = true;

        // keep going while the last round reached somewhere new
        while (foundNew) {
            foundNew = false;

            // every place first reached in this round...
            for (int from = 0; from < n; from++) {
                if (dist[from] == round) {

                    // ...sends walkers down each of its streets
                    for (int to = 0; to < n; to++) {
                        if (m[from][to] == 1 && dist[to] == -1) {
                            dist[to] = round + 1;
                            foundNew = true;
                        }
                    }
                }
            }

            round++;
        }

        return dist[j]; // still -1 if j was never reached
    }

    public static void main(String[] args) {
        System.out.println(
                findShortestPath(new int[][] { { 0, 0, 0 }, { 0, 0, 0 }, { 0, 0, 0 } }, 0, 1)); // -1
        System.out.println(
                findShortestPath(new int[][] { { 0, 0, 0 }, { 0, 0, 0 }, { 0, 0, 0 } }, 1, 1)); // 0
        System.out.println(
                findShortestPath(new int[][] { { 0, 1, 0, 0 }, { 0, 0, 1, 0 }, { 0, 0, 0, 1 }, { 1, 0, 0, 0 } }, 0, 2)); // 2
        System.out.println(
                findShortestPath(new int[][] { { 0, 1, 0, 1 }, { 0, 0, 0, 1 }, { 0, 0, 0, 0 }, { 0, 0, 1, 0 } }, 0, 2)); // 2
    }
}
