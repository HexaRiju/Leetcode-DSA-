class Solution {
    public int jump(int[] nums) {
        int n = nums.length, INF = 10001;
        int[] dp = new int[n];
        Arrays.fill(dp, INF);
        dp[n - 1] = 0;
        for(int i = n - 2; i >= 0; i--){
            for(int j = 1; j <= nums[i]; j++){
                if(i + j < n)
                    dp[i] = Math.min(dp[i], 1 + dp[i + j]);
            }
        }
        return dp[0];
    }
}