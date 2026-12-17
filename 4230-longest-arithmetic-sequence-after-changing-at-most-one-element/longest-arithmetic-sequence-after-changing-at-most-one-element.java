class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Longest arithmetic subarray ending at i
        for (int i = 1; i < n; i++) {

            if (i >= 2 &&
                (long) nums[i] - nums[i - 1] ==
                (long) nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;

            } else {
                left[i] = 2;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 2; i >= 0; i--) {

            if (i + 2 < n &&
                (long) nums[i + 1] - nums[i] ==
                (long) nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;

            } else {
                right[i] = 2;
            }
        }

        int ans = 2;

        // Check existing arithmetic subarrays
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);
        }

        // Change first or last element
        ans = Math.max(ans, right[1] + 1);
        ans = Math.max(ans, left[n - 2] + 1);

        // Try changing a middle element
        for (int i = 1; i < n - 1; i++) {

            // Extend only left or right
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            long diff = (long) nums[i + 1] - nums[i - 1];

            // Replacement must be an integer
            if (diff % 2 != 0) continue;

            long d = diff / 2;

            int l = 1;
            int r = 1;

            // Extend to the left
            if (i >= 2 &&
                (long) nums[i - 1] - nums[i - 2] == d) {

                l = left[i - 1];
            }

            // Extend to the right
            if (i + 2 < n &&
                (long) nums[i + 2] - nums[i + 1] == d) {

                r = right[i + 1];
            }

            ans = Math.max(ans, l + 1 + r);
        }

        return Math.min(ans, n);
    }
}