class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        if(s.contains(sub)) return true;

        Map<Character, Set<Character>> map = new HashMap<>();
        for(char[] arr : mappings){
            map.putIfAbsent(arr[0], new HashSet<>());
            map.get(arr[0]).add(arr[1]);
        }

        int k = sub.length();

        int left = 0;
        StringBuilder sb = new StringBuilder();
        StringBuilder val = new StringBuilder(sub);
        for(int right = 0; right < s.length(); right++){
            sb.append(s.charAt(right));
            if(sb.length() == k){
                
                int count = 0;
                for(int i = 0; i < sb.length(); i++){
                    char val1 = sb.charAt(i);
                    char val2 = val.charAt(i);

                    if(val1 == val2){    
                        count++;  
                    }
                    else if(map.containsKey(val2) && map.get(val2).contains(val1)){
                        count++;
                    }
                }
                if(count == k) return true;
                sb.deleteCharAt(0);
            }
            

        }
        return false;
    }
}