class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;

        for (int num : nums) {
            total += num;
        }

        long prefix = 0;
        long min = Long.MAX_VALUE;
        int ind = 0;

        for (int i = 0; i < n; i++) {

            prefix += nums[i];

            long first = prefix / (i + 1);

            long second = 0;

            if (i != n - 1) {
                long rightSum = total - prefix;
                second = rightSum / (n - i - 1);
            }

            long abs = Math.abs(first - second);

            if (abs < min) {
                min = abs;
                ind = i;
            }
        }

        return ind;
    }
}