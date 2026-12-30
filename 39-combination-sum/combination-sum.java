class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>>res=new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums,0,target,res,new ArrayList<>());
        return res;
        
    }
    private static void backtrack(int []nums,int k, int t, List<List<Integer>>res,List<Integer> p){
        if(t==0){
            res.add(new ArrayList<>(p));
            return ;
        }
        for(int i=k; i<nums.length; i++){
            if(t<nums[i])
               break;
            p.add(nums[i]);
            backtrack(nums,i,t-nums[i],res,p);
            p.remove(p.size()-1);
        }
    }
}