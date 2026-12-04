class Solution {
    public boolean canJump(int[] nums) {
        int dest = nums.length - 1;
        int maxReach = Integer.MIN_VALUE;
        int i = 0;
        while(i < nums.length){
            maxReach = Math.max(nums[i] + i, maxReach);
            if(maxReach >= dest)
                return true;
            else if(nums[i] == 0 && maxReach == i)
                return false;
            else
                i++;
        }
        return false;
    }
}