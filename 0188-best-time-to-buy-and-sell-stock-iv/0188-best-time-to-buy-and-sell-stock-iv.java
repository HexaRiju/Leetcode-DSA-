class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int t = k * 2;
        int[][] dp = new int[n + 1][t + 1];
        for(int i = n - 1; i >= 0; i--){
            for(int j = 1; j <= t; j++){
                if(j % 2 == 0)
                    dp[i][j] = Math.max(dp[i + 1][j - 1] - prices[i] , dp[i + 1][j]);
                if(j % 2 != 0)
                    dp[i][j] = Math.max(dp[i + 1][j - 1] + prices[i], dp[i + 1][j]);
            }
        }
        return dp[0][t];
    }
}