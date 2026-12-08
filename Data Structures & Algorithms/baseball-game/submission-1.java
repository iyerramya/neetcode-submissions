class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        for(String s : operations) {
            switch(s) {
                case "+": {
                    int top = stack.pop();
                    int newTop = top + stack.peek();
                    stack.push(top);
                    stack.push(newTop);
                    break;
                }
                case "D": {
                    stack.push(stack.peek()*2);
                    break;
                }
                case "C": {
                    stack.pop();
                    break;
                }
                default: {
                    stack.push(Integer.parseInt(s));
                    break;
                }
            }
        }
        int total = 0;
        while(!stack.isEmpty()) {
            total += stack.pop();
        }
        return total;
        
    }
}