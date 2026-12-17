class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        // 1. Precompute longest arithmetic subarray ending at i
        left[0] = 1;
        left[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        // 2. Precompute longest arithmetic subarray starting at i
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // 3. Try modifying each index i
        for (int i = 0; i < n; i++) {
            // Option A: Extend subarray ending at i - 1
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Option B: Extend subarray starting at i + 1
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Option C: Bridge nums[i - 1] and nums[i + 1] by changing nums[i]
            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
                    int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}