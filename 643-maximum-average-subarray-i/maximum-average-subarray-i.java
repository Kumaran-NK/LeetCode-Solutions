class Solution {
    public double findMaxAverage(int[] nums, int k) {
        if(nums.length == 1) return (double)nums[0];
        int j = 0;
        double max = Integer.MIN_VALUE;
        double sum = 0;
        for(int i = 0; i < nums.length; i++){
            
            if(i - j == k){
                max = Math.max(max, sum / (double)k);
                sum -= nums[j];
                j++;
            }
            sum += nums[i];
        }
        return Math.max(max, sum / (double) k);
    }
}