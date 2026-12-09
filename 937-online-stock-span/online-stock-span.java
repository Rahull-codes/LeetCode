class StockSpanner {
    private int idx = -1;
    Stack<Integer> st = null;
    ArrayList<Integer> arr = new ArrayList<>();

    public StockSpanner() {
        st = new Stack<Integer>();
    }

    public int next(int price) {
        int ans = 0;
        idx++;
        arr.add(price);

        while (!st.isEmpty() && arr.get(st.peek()) <= price) {
            st.pop();
        }

        if (st.isEmpty()) {
            ans = idx + 1;
        } else {
            ans = idx - st.peek();
        }

        st.push(idx);
        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */