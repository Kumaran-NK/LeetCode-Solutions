class Solution {
    public boolean checkStraightLine(int[][] coordinates) {
        int x1 = coordinates[0][0], y1 = coordinates[0][1], x2 = coordinates[1][0], y2 = coordinates[1][1];
        int x = x2 - x1;
        int y = y2 - y1;
        
        for(int[] cor : coordinates){

            int dx = cor[0];
            int dy = cor[1];

            if(x * (dy - y1) != y * (dx - x1)) return false;

        }
        return true;
    }
}