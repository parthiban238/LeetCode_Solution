class Solution {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        int playerDist = Math.abs(target[0]) + Math.abs(target[1]);
        int minGhostDist = Integer.MAX_VALUE;

        for (int[] ghost : ghosts) {
            int d = Math.abs(ghost[0] - target[0]) + Math.abs(ghost[1] - target[1]);
            minGhostDist = Math.min(minGhostDist, d);
        }

        return playerDist < minGhostDist;
    }
}