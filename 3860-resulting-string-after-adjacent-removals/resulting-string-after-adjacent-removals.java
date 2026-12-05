class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        int ind = 0;
        while(ind < s.length() ){
            if(!stack.isEmpty()){
                if((stack.peek() == 'z' && s.charAt(ind) == 'a') || (stack.peek() == 'a' && s.charAt(ind) == 'z')){
                    stack.pop();
                }
                else if((int)stack.peek() == (int)s.charAt(ind) - 1 || (int)stack.peek() - 1 == (int)s.charAt(ind)){
                    stack.pop();
                }
                else{
                    stack.push(s.charAt(ind));
                }
                ind++;
            }
            else{
                stack.push(s.charAt(ind));
                ind++;
            }
        }
        System.out.println(stack);
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        sb.reverse();
        return sb.toString();
    }
}