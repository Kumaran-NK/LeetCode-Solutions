class Solution {
    public String reverseVowels(String s) {
        List<Character> vowels = new ArrayList<>(List.of('A', 'E', 'I', 'O', 'U', 'a', 'e', 'i', 'o', 'u'));

        int left = 0, right = s.length() - 1;
        StringBuilder sb = new StringBuilder(s);
        while(left <= right){
            if(vowels.contains(sb.charAt(left)) && vowels.contains(sb.charAt(right))){
                char val = sb.charAt(left);
                sb.setCharAt(left, sb.charAt(right));
                sb.setCharAt(right, val);
                
                left++;
                right--;
            }
            else if(vowels.contains(sb.charAt(left))){
                right--;
            }
            else{
                left++;
            }
        }
        return sb.toString();
    }
}