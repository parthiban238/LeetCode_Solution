class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        long NEG_INF = Long.MIN_VALUE / 4;

    
        long[][] dp = new long[3][n];
        for (int s = 0; s < 3; s++) {
            java.util.Arrays.fill(dp[s], NEG_INF);
            dp[s][0] = events[0][s];
        }

        for (int i = 1; i < n; i++) {
            long[][] next = new long[3][n];
            for (int s = 0; s < 3; s++) {
                java.util.Arrays.fill(next[s], NEG_INF);
            }

            
            long[] bestFrom = new long[3];
            for (int prev = 0; prev < 3; prev++) {
                long best = NEG_INF;
                for (int k = 0; k < i; k++) {
                    if (dp[prev][k] > best) {
                        best = dp[prev][k];
                    }
                }
                bestFrom[prev] = best;
            }

            for (int cur = 0; cur < 3; cur++) {
                long ev = events[i][cur];

                
                for (int k = 0; k < i; k++) {
                    if (dp[cur][k] == NEG_INF) continue;
                    long penalty = (long) decay[cur] * (k + 1);
                    long cand = dp[cur][k] + ev - penalty;
                    if (cand > next[cur][k + 1]) {
                        next[cur][k + 1] = cand;
                    }
                }

                
                for (int prev = 0; prev < 3; prev++) {
                    if (prev == cur || bestFrom[prev] == NEG_INF) continue;
                    long cand = bestFrom[prev] + ev - transitionCost[prev][cur];
                    if (cand > next[cur][0]) {
                        next[cur][0] = cand;
                    }
                }
            }

            dp = next;
        }

        long ans = NEG_INF;
        for (int s = 0; s < 3; s++) {
            for (int k = 0; k < n; k++) {
                if (dp[s][k] > ans) {
                    ans = dp[s][k];
                }
            }
        }
        return ans;
    }
}