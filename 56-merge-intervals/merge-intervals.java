class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;

        Arrays.sort(intervals , (a , b) -> Integer.compare(a[0] , b[0] ));
        List<int[]> ls = new ArrayList<>();
        int i = 0 ;

        while( i < n){
            int start = intervals[i][0];
            int end = intervals[i][1];

            int j = i  + 1;

            while(j < n && end >= intervals[j][0]){
                end = Math.max(end , intervals[j][1]);
                j++;
            }

            ls.add(new int[]{start , end});

            i = j;
        }

        return ls.toArray(new int[0][]);
    }
}