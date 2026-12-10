class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0  , right = nums.length - 1 , mid = 0 ;

        while(left < right){
            mid = left + (right - left)/2;

            if (nums[mid + 1] > nums[mid]){
                left = mid +1 ;
            }else{
                right = mid ;
            }
        }

        return left;
    }
}