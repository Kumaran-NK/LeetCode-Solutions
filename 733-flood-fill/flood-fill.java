class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color) return image;
        bfs(image, sr, sc, color, image[sr][sc]);
        return image;
    }

    public void bfs(int[][] image, int i, int j, int color, int original){
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{i, j});
        image[i][j] = color;
        
        int[][] dirs = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

        while(!queue.isEmpty()){
            int[] arr = queue.poll();
            int r = arr[0];
            int c = arr[1];

            for(int[] dir : dirs){
                int nr = r +  dir[0];
                int nc = c + dir[1];

                if(nr >= 0 && nc >= 0 && nr < image.length && nc < image[0].length && image[nr][nc] == original){
                    queue.offer(new int[]{nr, nc});
                    image[nr][nc] = color;
                }
            }
        }
    }
}