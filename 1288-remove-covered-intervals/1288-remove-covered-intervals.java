class Solution {
    public int removeCoveredIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int count = intervals.length;

        for(int i = 0; i < intervals.length; i++) {
            for(int j = 0; j < intervals.length; j++) {

                if(i != j && intervals[j][0] <= intervals[i][0] &&
                   intervals[i][1] <= intervals[j][1]) {
                    count--;
                    break;
                }
            }
        }

        return count;
    }
}