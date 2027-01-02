class Solution {
    public int secondHighest(String s) {
        
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int val = c - '0';
                System.out.println(val);
                if(val > first){
                    second = first;
                    first = val;
                }
                else if(val > second && val != first){
                    second = val;
                }
            }
        }
        return second == Integer.MIN_VALUE ? -1 : second;
    }
}