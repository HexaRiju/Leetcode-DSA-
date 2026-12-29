class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = speed.length;
        int[][] pos = new int[n][2];
        for(int i = 0; i < n; i++){
            pos[i][0] = position[i];
            pos[i][1] = speed[i];
        }
        Arrays.sort(pos, (a, b) -> a[0] - b[0]);
        Stack<int[]> stack = new Stack<>();
        stack.push(pos[n - 1]);
        for(int i = n - 2; i >= 0; i--){
            double t1 = ((target - pos[i][0])*1.0) / pos[i][1];
            double t2 = ((target - stack.peek()[0])*1.0) / stack.peek()[1];
            if(t1 <= t2)
                continue;
            else
                stack.push(pos[i]);
        }
        return stack.size();
    }
}