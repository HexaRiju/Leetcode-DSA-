class Solution {
    public int minimumAverageDifference(int[] nums) {
        int min = 100000, r = 0;
        long prefixSum = 0, suffixSum = 0, sum = 0;
        int[] res = new int[nums.length];
        for(int i : nums)
            sum += i;
        for(int i = 0; i < nums.length; i++){
            prefixSum += nums[i];
            suffixSum = sum - prefixSum;
            long avg1 = prefixSum/(i + 1);
            long avg2 = 0;
            if(i != nums.length - 1)
                avg2 = suffixSum/(nums.length - i - 1);
            else
                avg2 = 0;
            res[i] = (int)Math.abs(avg1 - avg2);
        }
        for(int i = 0; i < res.length; i++){
            if(min > res[i]){
                min = res[i];
                r = i;
            } 
        }
        return r;
    }
}