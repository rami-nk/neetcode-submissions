class Solution {
    private static final int[][] NEIGHBOURS_COORDS = new int[][] {
        new int[] {0, 1},
        new int[] {0, -1},
        new int[] {1, 0},
        new int[] {-1, 0},
    };

    public int numIslands(char[][] grid) {
        int numberOfIslands = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    numberOfIslands++;
                    depthFirstSearch(i, j, grid);
                }
            }
        }

        return numberOfIslands;
    }

    private void depthFirstSearch(int i, int j, char[][] grid) {
        ArrayDeque<Integer[]> stack = new ArrayDeque<>();
        stack.push(new Integer[]{i, j});
        int n = grid.length;
        int m = grid[0].length;

        while (!stack.isEmpty()) {
            Integer[] coords = stack.pop();
            int y = coords[0];
            int x = coords[1];
            grid[y][x] = '0';

            for (int[] neighbourCoord : NEIGHBOURS_COORDS) {
                int n_y = y + neighbourCoord[0];
                int n_x = x + neighbourCoord[1];

                if (n_y >= 0 && n_y < n && n_x >= 0 && n_x < m
                    && grid[n_y][n_x] == '1') {
                    stack.push(new Integer[] {n_y, n_x});
                }
            }
        }
    }
}
