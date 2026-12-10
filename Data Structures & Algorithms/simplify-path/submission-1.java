class Solution {
    public String simplifyPath(String path) {
        String[] split = path.split("/");
        Stack<String> stack = new Stack<>();
        for(String s : split) {
            if(s.equals("") || s.equals(".")) {
                continue;
            }
            if(s.equals("..")) {
                if(!stack.isEmpty()) {
                     stack.pop();
                }
            } else {
                stack.push(s);
            }
        }
        if(stack.isEmpty()) {
            return "/";
        }
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()) {
            sb.insert(0,"/"+stack.pop());
        }
        return sb.toString();
    }
}