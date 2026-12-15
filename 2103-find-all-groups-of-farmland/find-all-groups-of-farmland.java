class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> result = new ArrayList<>();
        for(int i = 0; i < land.length; i++){
            for(int j = 0; j < land[0].length ; j++){
                int[] sub = new int[4];
                if(land[i][j] == 1){
                    sub[0] = i;
                    sub[1] = j;
                    dfs(land, i, j, sub);

                    result.add(sub);
                }
            }
            
        }
        return result.toArray(new int[result.size()][]);
    }
    public void dfs(int[][] land, int i, int j, int[] result){
        if(i < 0 || i >= land.length || j < 0 || j >= land[0].length) {
            return;
        }
        if(land[i][j] == 0) {
            return;
        }

        result[2] = Math.max(result[2], i);
        result[3] = Math.max(result[3], j);

        land[i][j] = 0;
        dfs(land, i, j + 1, result);
        dfs(land, i + 1, j, result);
    }
}