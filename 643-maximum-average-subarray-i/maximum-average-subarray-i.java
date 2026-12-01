class Solution {
    public double findMaxAverage(int[] nums, int k) {

        double max_avg = Double.MIN_VALUE, sum = 0;
        int i = 0 ;

        for (; i < k; i++) {
            sum += nums[i];
        }

        max_avg = sum / k;
        int j = 0 ;

        while (i < nums.length) { 
            sum = sum - nums[j] + nums[i];
            j++;i++;
            max_avg = Math.max(max_avg, sum / k);
        }

        return max_avg;
    }
}