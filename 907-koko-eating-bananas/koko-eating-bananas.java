class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for(int i : piles){
            high = Math.max(high, i);
        }

        while(low < high){
            int mid = low + (high - low) / 2;

            if(canEat(piles, mid, h)){
                high = mid;
            }
            else{
                low = mid + 1;
            }
        }
        return low;
    }
    public boolean canEat(int[] piles, int speed, int h){
        long hours = 0;
        for(int pile : piles){
            hours += pile/speed;

            if(pile % speed != 0){
                hours += 1;
            }
        }
        return hours <= h;
    }
}