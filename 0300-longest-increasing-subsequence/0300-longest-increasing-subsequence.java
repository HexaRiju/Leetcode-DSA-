class Solution {
    public int lengthOfLIS(int[] nums) {
        int max = 0, n = nums.length;
        int[] res = new int[n];
        for(int i = 0; i < n; i++){
            max = ++ res[i];
            for(int j = 0; j < i; j++){
                if(nums[j] < nums[i])
                    max = Math.max(max, res[j] + 1);
            }
            res[i] = max;
        }
        System.out.println(Arrays.toString(res));
        max = 1;
        for(int i : res)
            max = Math.max(max, i);
        return max;    
    }
}