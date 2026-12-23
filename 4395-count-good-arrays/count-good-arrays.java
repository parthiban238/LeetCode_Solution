class Solution {
    private static final int MOD = 1_000_000_007;

    public int countGoodArrays(int[] nums) {
        int n = nums.length;
        int maxVal = 0;
        for (int x : nums) {
            if (x > maxVal) {
                maxVal = x;
            }
        }

        long[] dp = new long[maxVal + 2];
        for (int v = 1; v <= nums[0]; v++) {
            dp[v] = 1;
        }

        for (int i = 1; i < n; i++) {
            long[] next = new long[maxVal + 2];
            int limit = nums[i];
            for (int v = 1; v <= limit; v++) {
                long ways = dp[v - 1] + dp[v] + dp[v + 1];
                next[v] = ways % MOD;
            }
            dp = next;
        }

        long ans = 0;
        for (int v = 1; v <= nums[n - 1]; v++) {
            ans = (ans + dp[v]) % MOD;
        }
        return (int) ans;
    }
}