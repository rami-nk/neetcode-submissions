class Solution {
    record Coordinate(int x, int y) {}

    private static final int INF = 2147483647;

    public void islandsAndTreasure(int[][] grid) {

        for (int y=0; y < grid.length; y++) {
            for (int x=0; x < grid[y].length; x++) {
                if (grid[y][x] == 0) {
                    getPathToTreasure(new Coordinate(x, y), grid);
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
    record Step(Coordinate coord, int distance) {}
    private List<Coordinate> getPathToTreasure(Coordinate start, int[][] grid) {
        Set<Coordinate> visited = new HashSet<>();
        visited.add(start);
        Queue<Step> queue = new ArrayDeque<>();
        queue.offer(new Step(start, 0));

        while (!queue.isEmpty()) {
            Step curr = queue.poll();
            Coordinate currCoord = curr.coord;
            int dist = curr.distance;

            grid[currCoord.y][currCoord.x] = Math.min(grid[currCoord.y][currCoord.x], dist);

            for (var neigh : NEIGH) {
                int x = currCoord.x + neigh.x;
                int y = currCoord.y + neigh.y;
                var newCoord = new Coordinate(x, y);
                if (x < grid[0].length && x >= 0 && y >= 0 && y < grid.length &&
                !visited.contains(newCoord) && grid[y][x] > 0) {
                    visited.add(newCoord);
                    queue.offer(new Step(newCoord, dist + 1));
                }
            }
        }

        return List.of();
    }
}
