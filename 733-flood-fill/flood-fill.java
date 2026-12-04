class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color) return image;
        dfs(image, sr, sc, color, image[sr][sc]);
        return image;
    }

    public void dfs(int[][] image, int i, int j, int color, int original){
        if(i < 0 || j < 0 || i >= image.length || j >= image[0].length) return;
        if(image[i][j] != original || image[i][j] == color) return;

        image[i][j] = color;

        dfs(image, i + 1, j , color, original);
        dfs(image, i, j + 1, color, original);
        dfs(image, i - 1, j, color, original);
        dfs(image, i, j - 1, color, original);
    }
}