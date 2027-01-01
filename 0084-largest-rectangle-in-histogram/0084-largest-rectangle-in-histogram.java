class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> stack = new Stack<>();
        int area = heights[0], min = heights[0], index = 0, n = heights.length;
        stack.push(new int[]{heights[0], 0});
        for(int i = 1; i < heights.length; i++){
            index = i;
            while(!stack.isEmpty() && stack.peek()[0] > heights[i]){
                int height = stack.peek()[0];
                index = stack.peek()[1];
                area = Math.max(area, (i - index) * height);
                stack.pop();
            }
            stack.push(new int[]{heights[i], index});
        }
        for(int[] i : stack){
            area = Math.max(area, (n - i[1]) * i[0]);
        }
        return area;
    }
}