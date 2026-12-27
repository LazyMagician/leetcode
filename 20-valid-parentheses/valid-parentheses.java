class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        if(s.length()%2 != 0) return false;
        for(char c:s.toCharArray()){
            if(stack.isEmpty()) {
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

        return stack.isEmpty();
    }
}