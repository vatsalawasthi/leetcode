class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        // Maximum product without using replacement
        long ans = Math.max(
            (long) nums[n-1] * nums[n-2] * nums[n-3],
            (long) nums[0] * nums[1] * nums[n-1]
        );

        // Find two largest absolute values
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long val = Math.abs((long) num);

            if (val >= max1) {
                max2 = max1;
                max1 = val;
            }
            else if (val > max2) {
                max2 = val;
            }
        }

        // Replace one element with an optimal value
        long product = max1 * max2 * 100000L;

        ans = Math.max(ans, product);

        return ans;
    }
}