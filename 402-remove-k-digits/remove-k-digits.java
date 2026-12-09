class Solution {
    public String removeKdigits(String num, int k) {

        Stack<Integer> st = new Stack<>();

        char[] ch = num.toCharArray();
        for (char e : ch) {

            while (!st.isEmpty() && st.peek() > (e - '0') && k > 0) {
                k--;
                st.pop();
            }

            st.push(e - '0');
        }

        while(!st.isEmpty() && k > 0 ){
            st.pop();
            k--;
        }

        StringBuilder str = new StringBuilder();

        while(!st.empty()){
            str.append(st.pop());
        }

        str.reverse();

        int i = 0 ;
        while( i < str.length() && str.charAt(i) == '0'){
           i++;
        }

        String ans = str.substring(i);

        return ans.isEmpty() ? "0" : ans;
        
    }
}