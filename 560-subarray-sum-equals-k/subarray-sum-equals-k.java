class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);
        int cumsum = 0, ans = 0;
        for (int i = 0; i < nums.length; i++) {
            cumsum += nums[i];

            if (mp.containsKey(cumsum -k )) {
                ans += mp.get(cumsum - k);
            }
            
            mp.put(cumsum, mp.getOrDefault(cumsum, 0) + 1);

        }
        return ans;
    }
}