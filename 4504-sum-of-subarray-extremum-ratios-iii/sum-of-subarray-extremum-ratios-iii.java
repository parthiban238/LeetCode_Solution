class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        int n = nums.length;
        int i = 0;
        
        while(i<n) {
            long ct = 1;
            while(i+1<n && nums[i]==nums[i+1]) {
                ct++;
                i++;
            }
            ans+=(ct*(ct+1)/2);
            i++;
        }
        return ans;
    }
}