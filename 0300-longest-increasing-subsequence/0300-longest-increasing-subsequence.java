class Solution {
    public int lengthOfLIS(int[] nums) {
        int[][] dp = new int [nums.length][nums.length + 1];
        for(int[] i : dp)
            Arrays.fill(i, -1);
        return fun(nums, -1, 0, dp);
    }
    public int fun(int[] nums, int prev, int i, int[][] dp){
        if(i == nums.length)
            return 0;
        if(dp[i][prev + 1] != -1)
            return dp[i][prev + 1];
        int skip = fun(nums, prev, i + 1, dp);
        int take = 0;
        if(prev == -1 || nums[prev] < nums[i])
            take = 1 + fun(nums, i, i + 1, dp);
        
        dp[i][prev + 1] = Math.max(take, skip);
        return dp[i][prev + 1];
    }
}