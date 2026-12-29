class Solution {

    public int lengthOfLongestSubstring(String s) {
        int[] freq = new int[128];
        Arrays.fill(freq , -1);
        int i = -1, maxlen = 0;
        for (int j = 0; j < s.length(); j++) {
            if (freq[s.charAt(j)] == -1) {
                freq[s.charAt(j)] = j;
            }else{
                i = Math.max(i , freq[s.charAt(j)] );
                freq[s.charAt(j)] = j;
                // if(j == i) j++;
            }
            maxlen = Math.max(maxlen , j - i);
        }
        return maxlen;
    }
}