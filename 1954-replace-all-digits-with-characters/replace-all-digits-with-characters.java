class Solution {
    public String replaceDigits(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        Map<Integer, Character> keyMap = new HashMap<>();
        int inx = 0;
        for(char c = 'a' ; c <= 'z' ; c++){
            map.put(c, inx);
            keyMap.put(inx, c);
            inx++;
        }
        StringBuilder sb = new StringBuilder(s);
        for(int i = 0; i < s.length() - 1; i+=2){
            char c = sb.charAt(i);
            int val = sb.charAt(i + 1) - '0';

            int ind = map.get(c) + val;
            char newVal = keyMap.get(ind);

            sb.setCharAt(i + 1, newVal);
        }
        return sb.toString();
    }
}