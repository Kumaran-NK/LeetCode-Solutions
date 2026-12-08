class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];

        prefix[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        long min = Long.MAX_VALUE;
        int ind = 0;

        for (int i = 0; i < n; i++) {

            long first = prefix[i] / (i + 1);

            long second = 0;

            if (i != n - 1) {
                long rightSum = prefix[n - 1] - prefix[i];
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