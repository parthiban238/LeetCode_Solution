class Solution {
    public int[] transformArray(int[] nums) {
        int r[]=new int[nums.length];
        int z=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]%2==0){
              r[z++]=0;
            }
            else{
                r[z++]=1;
            }
        }
        Arrays.sort(r);
        return r;
        
    }
}