class Solution {
    public boolean canJump(int[] nums) {
        Boolean[] dp = new Boolean[nums.length];
        Arrays.fill(dp, null);
        return fun(nums, 0, nums.length - 1, dp);
    }
    public boolean fun(int[] arr, int index, int n, Boolean[] dp){
        boolean b = false;
        if(index >= n)
            return true;
        if(arr[index] == 0)
            return false;
        if(dp[index] != null)
            return dp[index];
        for(int i = 1; i <= arr[index]; i++)
            b = b || fun(arr, index + i, n, dp);
        dp[index] = b;
        return b;
    }
}