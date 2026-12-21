package dsa;

// LC 200 — Number of Islands
// Accepted on LeetCode (2026-12-21)
// Time: O(M * N) | Space: O(M * N) worst-case recursion stack
public class P057_NumberOfIslands {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    grid[r][c] = 0;
                    markIsland(r, c, grid);
                    islands++;
                }
            }
        }

        return islands;
    }

    public void markIsland(int row, int col, char[][] grid) {
        recurse(row + 1, col, grid);
        recurse(row - 1, col, grid);
        recurse(row, col + 1, grid);
        recurse(row, col - 1, grid);
        return;
    }

    public void recurse(int row, int col, char[][] grid) {
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) return;
        if (grid[row][col] != '1') return;
        grid[row][col] = '#';
        markIsland(row, col, grid);
        return;
    }
}
