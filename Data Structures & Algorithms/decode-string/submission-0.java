class Solution {
    public String decodeString(String s) {
        Stack<String> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == ']') {
                // 1. Pop the substring inside brackets
                StringBuilder sb = new StringBuilder();
                while (!stack.peek().equals("[")) {
                    sb.insert(0, stack.pop());
                }
                stack.pop(); // Remove '['

                // 2. Pop all consecutive digits for multi-digit k
                StringBuilder num = new StringBuilder();
                while (!stack.isEmpty() && stack.peek().matches("\\d+")) {
                    num.insert(0, stack.pop());
                }
                int repeat = Integer.parseInt(num.toString());

                // 3. Repeat the substring properly and push back
                stack.push(sb.toString().repeat(repeat));
            } else {
                stack.push(String.valueOf(c));
            }
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.insert(0, stack.pop());
        }
        return result.toString();
    }
}