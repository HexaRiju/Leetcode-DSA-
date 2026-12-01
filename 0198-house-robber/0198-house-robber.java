class Solution {
    public int rob(int[] nums) {
        int[][] diary = new int[nums.length][2];
        for(int i = 0; i < diary.length; i++){
            for(int j = 0; j < diary[0].length; j++){
                diary[i][j] = -1;
            }
        }
        return Dp(nums, 0, 1, diary, nums.length);
    }
    public int Dp(int[] arr, int i, int option, int[][] diary, int n){
        if(i == n)
            return 0;
        else if(option == 0){
            if(diary[i][option] != -1)
                return diary[i][option];
            diary[i][option] = Dp(arr, i + 1, 1, diary, n);
            return diary[i][option];
        }
        else{
            if(diary[i][option] != -1)
                return diary[i][option];
            int c1 = arr[i] + Dp(arr, i + 1, 0, diary, n);
            int c2 = Dp(arr, i + 1, 1, diary, n);
            int max = Math.max(c1, c2);
            diary[i][option] = max;
            return max;
        }
    }
}