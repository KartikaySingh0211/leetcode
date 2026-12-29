class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        if (k == 1) {
            return nums.clone();
        }
        if (k == n) {
            int max = nums[0];
            for (int i = 1; i < n; i++) {
                max = Math.max(max, nums[i]);
            }
            return new int[]{max};
        }
        if (k == 2) {
            int m = n - 1;
            int[] res = new int[m];
            for (int i = 0; i < m; i++) {
                res[i] = Math.max(nums[i], nums[i + 1]);
            }
            return res;
        }

        int m = n - k + 1;
        int[] res = new int[m];
        int km1 = k - 1;
        int lastInteriorStart = m - k; // Guarantees end < m and end + km1 < n

        int start = 0;
        for (; start <= lastInteriorStart; start += k) {
            int end = start + km1;

            // 1. Suffix max of block [start .. end] written directly into res[start .. end]
            int max = nums[end];
            res[end] = max;
            for (int i = end - 1; i >= start; i--) {
                max = Math.max(max, nums[i]);
                res[i] = max;
            }

            // 2. Prefix max of next block [end + 1 .. end + km1] merged into res[start + 1 .. end]
            //    immediately while res[start .. end] is still hot in L1 cache
            int pref = nums[end + 1];
            res[start + 1] = Math.max(res[start + 1], pref);
            for (int out = start + 2; out <= end; out++) {
                pref = Math.max(pref, nums[out + km1]);
                res[out] = Math.max(res[out], pref);
            }
        }

        // Final boundary block (at most one, where start < m and end >= m)
        if (start < m) {
            int end = start + km1;

            // 1a. Accumulate suffix max for tail [m .. end] in a register (no res write)
            int max = nums[end];
            for (int i = end - 1; i >= m; i--) {
                max = Math.max(max, nums[i]);
            }

            // 1b. Write suffix max for remaining windows [start .. m - 1]
            for (int i = m - 1; i >= start; i--) {
                max = Math.max(max, nums[i]);
                res[i] = max;
            }

            // 2. Merge prefix max of trailing partial block [end + 1 .. n - 1] into res[start + 1 .. m - 1]
            int nextStart = end + 1;
            if (nextStart < n) {
                int pref = nums[nextStart];
                res[start + 1] = Math.max(res[start + 1], pref);
                for (int j = nextStart + 1; j < n; j++) {
                    pref = Math.max(pref, nums[j]);
                    res[j - km1] = Math.max(res[j - km1], pref);
                }
            }
        }

        return res;
    }
}