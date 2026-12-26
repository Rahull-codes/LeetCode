class Solution {
    public int maxProduct(int[] nums) {
        int prod1 = 1 , prod2 = 1 , maxprod = Integer.MIN_VALUE;
        int n = nums.length; 
        for(int i = 0 , j = n -1 ; i < n ; i++ , j--){
            prod1 *= nums[i];
            prod2 *= nums[j];
            maxprod = Math.max(maxprod , Math.max(prod1 , prod2) );
            if(prod1 == 0) prod1 = 1;
            if(prod2 == 0) prod2 = 1;
        }
        return maxprod;
    }
}