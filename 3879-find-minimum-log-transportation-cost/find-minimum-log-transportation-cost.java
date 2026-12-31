class Solution {
    public long minCuttingCost(int n, int m, int k) {
        long cost = 0;

        if (n > k) {
            long rem = (long) n - k;
            cost += (long) k * rem;
        }

        if (m > k) {
            long rem = (long) m - k;
            cost += (long) k * rem;
        }

        return cost;
    }
}