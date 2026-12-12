class Solution {
    public int maximumProduct(int[] nums) {
       int max  = Integer.MIN_VALUE;
       int secMax = Integer.MIN_VALUE;
       int thirdMax = Integer.MIN_VALUE;

       int min = Integer.MAX_VALUE;
       int secMin = Integer.MAX_VALUE;

       for(int i : nums){
            if(i > max){
                thirdMax = secMax;
                secMax = max;
                max = i;
            }
            else if(i > secMax){
                thirdMax = secMax;
                secMax = i;
            }
            else if(i > thirdMax){
                thirdMax = i;
            }

            if(i < min){
                secMin = min;
                min = i;
            }
            else if(i < secMin){
                secMin = i;
            }
       }

       return Math.max(max * secMax * thirdMax, max * secMin * min);
    }
}