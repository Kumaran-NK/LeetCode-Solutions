class Solution {
    public int max = 0;
    public int maxAreaOfIsland(int[][] grid) {
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    int val = bfs(grid, i, j);
                    max = Math.max(max, val);
                }
            }
        }
        return max;
    }
    public int bfs(int[][] grid, int i, int j){
        
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{i, j});
        grid[i][j] = 0;
        int[][] dirs = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

        int count = 1;
        while(!queue.isEmpty()){
            int[] arr = queue.poll();
            int r = arr[0];
            int c = arr[1];

            for(int[] dir : dirs){
                int nr = r + dir[0];
                int nc = c + dir[1];

                if(nr >= 0 && nc >= 0 && nr < grid.length && nc < grid[0].length && grid[nr][nc] == 1){
                    count++;
                    queue.offer(new int[]{nr, nc});
                    grid[nr][nc] = 0; 
                }
            }
      
        }
          return count;
    }
}