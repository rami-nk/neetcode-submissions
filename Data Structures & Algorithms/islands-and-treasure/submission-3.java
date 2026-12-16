class Solution {
    record Coordinate(int x, int y) {}

    private static final int INF = 2147483647;

    public void islandsAndTreasure(int[][] grid) {

        for (int y=0; y < grid.length; y++) {
            for (int x=0; x < grid[y].length; x++) {
                if (grid[y][x] == 0) {
                    markShortestPaths(x, y, grid);
                }
            }
        }
    }

    private static final List<Coordinate> NEIGH = List.of(
            new Coordinate(0, 1),
            new Coordinate(0, -1),
            new Coordinate(1, 0),
            new Coordinate(-1, 0)
    );
    private void markShortestPaths(int x, int y, int[][] grid) {
        Set<String> visited = new HashSet<>();
        visited.add(x + "," + y);
        Queue<Integer[]> queue = new ArrayDeque<>();
        queue.offer(new Integer[]{x, y, 0});

        while (!queue.isEmpty()) {
            var curr = queue.poll();
            int cx = curr[0];
            int cy = curr[1];
            int dist = curr[2];

            grid[cy][cx] = Math.min(grid[cy][cx], dist);

            for (var neigh : NEIGH) {
                x = cx + neigh.x;
                y = cy + neigh.y;
                if (x < grid[0].length && x >= 0 && y >= 0 && y < grid.length &&
                !visited.contains(x + "," + y) && grid[y][x] > 0) {
                    visited.add(x + "," + y);
                    queue.offer(new Integer[]{x, y, dist + 1});
                }
            }
        }
    }
}
