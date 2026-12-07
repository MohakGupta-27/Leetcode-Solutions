class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited  = new boolean[n][m];
        int maxarea = 0;
        for(int i = 0; i < n ; i++){
            for(int j = 0; j < m;j++){
                if(grid[i][j] == 1 && !visited[i][j]){
                    int area = dfs(grid,i,j,visited);
                    maxarea = Math.max(area,maxarea);
                }
            }
        }
        return maxarea;
    }
    public int dfs(int[][] grid,int r,int c,boolean[][] visited){
        int n = grid.length;
        int m = grid[0].length;
        if(r < 0 || c < 0 || r >= n || c >= m || grid[r][c] != 1 || visited[r][c]){return 0;}
        visited[r][c] = true;
        int count = 1;

        count += dfs(grid, r + 1, c, visited);
        count += dfs(grid, r - 1, c, visited);
        count += dfs(grid, r, c - 1, visited);
        count += dfs(grid, r, c + 1, visited);

        return count;
    }
}