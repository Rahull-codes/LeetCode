class Solution {
    public int majorityElement(int[] nums) {
        int majority = nums.length / 2;

        HashMap<Integer , Integer> mp = new HashMap<>();

        for(int ele : nums){
            mp.put(ele , mp.getOrDefault(ele , 0) + 1);
            if(mp.get(ele) > majority){
                return ele;
            }
        }

        return -1;
    }
}