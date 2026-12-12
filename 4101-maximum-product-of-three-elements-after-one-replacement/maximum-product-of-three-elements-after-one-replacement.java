class Solution {
    public long maxProduct(int[] nums) {
        long max = 0;
        long secMax = 0;

        for(int i : nums){
            long val = Math.abs(i);
            if(val > max){
                secMax = max;
                max = val;
                
            }
            else if(val > secMax){
                secMax = val;
            }
        }
        
        return max * secMax * 100000L;
    }
}