class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Map<Integer, Integer> map = new LinkedHashMap<>();
        // List<Integer> list = new ArrayList<>();
        // for(int i : nums){
        //     list.add(i);
        // }

        // for(int[] arr : operations){
        //     map.put(arr[0], arr[1]);
        // }

        // for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        //    int ind = list.indexOf(entry.getKey());
        //    if(ind != -1){
        //         list.set(ind, entry.getValue());
        //         nums[ind] = entry.getValue();
        //    }
        // }
        // return nums;


        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }

        for(int[] arr : operations){
            int ind = map.get(arr[0]);
            nums[ind] = arr[1];

            map.remove(arr[0]);
            map.put(arr[1], ind);

        }
        return nums;
    }
}