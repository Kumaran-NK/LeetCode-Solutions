class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();

        for(int i : bulbs){
            if(!result.isEmpty() && result.contains(i)){
                result.remove(Integer.valueOf(i));
            }
            else{
                result.add(i);
            }  
        }
        Collections.sort(result);
        return result;
    }
}