class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);
        List<int[]> ans=new ArrayList<>();
        ans.add(intervals[0]);
        for(int i=1; i<intervals.length; i++){
         int[] current = ans.get(ans.size() - 1);
            int[] next = intervals[i];
        if(next[0]<=current[1]){
            current[1]=Math.max(next[1], current[1]);
        }else{
ans.add(next);
        }
    }
       return ans.toArray(new int[ans.size()][]); 
    }
}