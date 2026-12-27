class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        if(s.length()%2 != 0) return false;
        for(char c:s.toCharArray()){
            // if(stack.isEmpty()) {
            //     stack.push(c);
            //     continue;
            // }
            Character curr = stack.isEmpty()?'#':stack.peek(); 
            if(c == '(' || c == '{' || c == '[')stack.push(c);
            else if( curr == '(' && c == ')') stack.pop();
            else if(curr == '{' && c == '}') stack.pop();
            else if(curr == '[' && c == ']') stack.pop();
            else return false;
        }

        return stack.isEmpty();
    }
}