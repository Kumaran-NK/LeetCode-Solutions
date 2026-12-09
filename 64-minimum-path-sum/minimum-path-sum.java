class Solution {
    public int minPathSum(int[][] grid) {
        int[][] dp = new int[grid.length][grid[0].length];
        for(int[] arr : dp){
            Arrays.fill(arr, -1);
        }
        return helper(grid, 0, 0, dp);

    } 
    public int helper(int[][] grid, int i, int j, int[][] dp){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) return Integer.MAX_VALUE;
        if(dp[i][j] != -1) return dp[i][j];
        if(i == grid.length - 1 && j == grid[0].length - 1) return grid[i][j];

        int right =  helper(grid, i, j + 1, dp);
        int down =  helper(grid, i + 1, j, dp);

        return dp[i][j] = grid[i][j] + Math.min(right, down);
    }  
}