class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(char c:s.toCharArray()){
            if(stack.empty()) {
                stack.push(c);
                continue;
            }
            Character curr = stack.peek(); 
            if( curr == '(' && c == ')') stack.pop();
            else if(curr == '{' && c == '}') stack.pop();
            else if(curr == '[' && c == ']') stack.pop();
            else if(curr == ')' || curr == '}' || curr == ']') return false;
            else if(curr == '(' || curr == '{' || curr == '[')stack.push(c);
        }

        return stack.empty();
    }
}