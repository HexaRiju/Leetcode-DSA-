class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        stack.push(asteroids[0]);
        int i = 1;
        while(i < asteroids.length){
            if(stack.isEmpty()){
                stack.push(asteroids[i]);
                i++;
                if(i == asteroids.length)
                    break;
            }
            if(asteroids[i] > 0 && stack.peek() > 0)
                stack.push(asteroids[i]);
            else if(asteroids[i] < 0 && stack.peek() < 0)
                stack.push(asteroids[i]);
            else if(asteroids[i] > 0 && stack.peek() < 0)
                stack.push(asteroids[i]);
            else{
                int a1 = (int)Math.abs(asteroids[i]);
                int a2 = (int)Math.abs(stack.peek());
                if(a1 > a2){
                    stack.pop();
                    continue;
                }
                else if(a1 < a2){
                    i++;
                    continue;
                }
                else
                    stack.pop();
            }
            i++;
        }
        int[] res = new int[stack.size()];
        for(int j = 0; j < stack.size(); j++)
            res[j] = stack.get(j);
        return res;
    }
}