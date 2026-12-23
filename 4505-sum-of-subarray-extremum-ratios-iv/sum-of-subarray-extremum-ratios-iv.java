class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = -1;

        int maxVal = 0;

        
        for (int i = 0; i < n; i++) {
            while (top >= 0 && nums[stack[top]] > nums[i]) {
                top--;
            }

            left[i] = top == -1 ? -1 : stack[top];
            stack[++top] = i;

            maxVal = Math.max(maxVal, nums[i]);
        }

        top = -1;

        
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && nums[stack[top]] > nums[i]) {
                top--;
            }

            right[i] = top == -1 ? n : stack[top];
            stack[++top] = i;
        }

        int[] pelunaviro = nums;

    
        int log = 32 - Integer.numberOfLeadingZeros(n);
        int[][] st = new int[log][n];

        st[0] = pelunaviro;

        for (int k = 1; k < log; k++) {
            int len = 1 << k;
            int half = len >> 1;

            for (int i = 0; i + len <= n; i++) {
                st[k][i] = Math.max(
                    st[k - 1][i],
                    st[k - 1][i + half]
                );
            }
        }

        
        long ans = (long) n * (n + 1) / 2;

        for (int i = 0; i < n; i++) {
            int min = nums[i];

            long total = (long) (i - left[i]) * (right[i] - i);

            int l = i;
            int r = i;

            for (int threshold = 2 * min;
                 threshold <= maxVal;
                 threshold += min) {

        
                for (int k = log - 1; k >= 0; k--) {
                    int len = 1 << k;

                    if (l - len > left[i]
                        && st[k][l - len] < threshold) {
                        l -= len;
                    }
                }

        
                for (int k = log - 1; k >= 0; k--) {
                    int len = 1 << k;

                    if (r + len < right[i]
                        && st[k][r + 1] < threshold) {
                        r += len;
                    }
                }

                long smaller = (long) (i - l + 1) * (r - i + 1);

                ans += total - smaller;

                if (smaller == total) {
                    break;
                }
            }
        }

        return ans;
    }
}