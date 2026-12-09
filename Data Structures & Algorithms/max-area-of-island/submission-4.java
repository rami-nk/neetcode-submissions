class Solution {
    private static final int[][] NEIGHBOURS_COORDS = new int[][] {
        new int[] {0, 1},
        new int[] {0, -1},
        new int[] {1, 0},
        new int[] {-1, 0},
    };

    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    maxArea = Math.max(depthFirstSearch(i, j, grid), maxArea);
                }
            }
        }

        return maxArea;
    }

    private int depthFirstSearch(int i, int j, int[][] grid) {
                ArrayDeque<Integer[]> stack = new ArrayDeque<>();
        stack.push(new Integer[]{i, j});
        int count = 0;
        grid[i][j] = 0;

        while (!stack.isEmpty()) {
            Integer[] coords = stack.pop();
            count++;
            int y = coords[0];
            int x = coords[1];

            for (int[] neighbourCoord : NEIGHBOURS_COORDS) {
                int n_y = y + neighbourCoord[0];
                int n_x = x + neighbourCoord[1];

                if (n_y >= 0 && n_y < grid.length &&
                    n_x >= 0 && n_x < grid[0].length &&
                    grid[n_y][n_x] == 1) {
                    grid[n_y][n_x] = 0;
                    stack.push(new Integer[]{n_y, n_x});
                }
            }
        }

        return count;
    }
}
