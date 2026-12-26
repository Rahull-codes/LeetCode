class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ls =new ArrayList<>();
        int n = nums.length;
        int l = 0 , r = 0 ;
        for(int i = 0 ; i < n-1 ; i++){
            if(nums[i] + 1 != nums[i+1]){
                if(l != r ){
                    ls.add(Integer.toString(nums[l])+ "->" + Integer.toString(nums[r]));
                }else{
                    ls.add(Integer.toString(nums[l]));
                }
                l = i+1;
            }
            r++;
        }

        if(r != (n)){
          if(l != r ){
                    ls.add(Integer.toString(nums[l])+ "->" + Integer.toString(nums[r]));
                }else{
                    ls.add(Integer.toString(nums[l]));
                }
        }
        return ls;
    }
}