class Solution {
    int cnt;
    Integer[] dp;
    public int solve(int[] nums, int tg){
        if(tg==0){
            return 1;
        }
        if(dp[tg]!=null){
            return dp[tg];
        }

        int cnt = 0;
        for (int i = 0; i < nums.length; i++) {
            if(tg>=nums[i]){
                cnt += solve(nums,tg-nums[i]);
            }
            
        }
        return dp[tg] = cnt;
    }
    public int combinationSum4(int[] nums, int target) {
        dp = new Integer[target+1];
        return solve(nums,target);
        
    }
}