class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;

        int i = 0;

        while (i < n) {

            int j = i;

            // Find consecutive block
            while (j < n && nums[j] == nums[i]) {
                j++;
            }

            int blockSize = j - i;

            // Check whether this block has an eligible pivot
            if (j - 1 >= 1 && i <= n - 2) {
                long cost = (long) (n - blockSize) * nums[i];
                ans = Math.min(ans, cost);
            }

            i = j;
        }

        return ans;
    }
}