class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stack = new Stack<>();
        if (tokens.length == 1)
            return Integer.parseInt(tokens[0]);
        stack.push(tokens[0]);
        int i = 1;
        while (!stack.isEmpty() && i < tokens.length) {
            int temp1 = 0, temp2 = 0;
            if (tokens[i].equals("+")) {
                temp1 = Integer.parseInt(stack.pop());
                temp2 = Integer.parseInt(stack.pop());
                temp1 = temp2 + temp1;
                stack.push(Integer.toString(temp1));
            } else if (tokens[i].equals("-")) {
                temp1 = Integer.parseInt(stack.pop());
                temp2 = Integer.parseInt(stack.pop());
                temp1 = temp2 - temp1;
                stack.push(Integer.toString(temp1));
            } else if (tokens[i].equals("*")) {
                temp1 = Integer.parseInt(stack.pop());
                temp2 = Integer.parseInt(stack.pop());
                temp1 = temp2 * temp1;
                stack.push(Integer.toString(temp1));
            } else if (tokens[i].equals("/")) {
                temp1 = Integer.parseInt(stack.pop());
                temp2 = Integer.parseInt(stack.pop());
                temp1 = temp2 / temp1;
                stack.push(Integer.toString(temp1));
            } else {
                stack.push(tokens[i]);
            }
            i++;
        }
        return Integer.parseInt(stack.pop());
    }
}
