class Solution {
    public int leastInterval(char[] tasks, int n) {
       HashMap<Character, Integer> map=new HashMap<>();
       for(int i=0; i<tasks.length; i++){
        char ch=tasks[i];
        map.put(ch, map.getOrDefault(ch, 0)+1);
        } 
        PriorityQueue<Integer> pq=new PriorityQueue(Collections.reverseOrder());
        for(int freq: map.values()){
            pq.add(freq);
        }
       int time=0;
       while(!pq.isEmpty()){
        ArrayList<Integer> temp=new ArrayList<>();
        int cycle=n+1;
        for(int i=0; i<cycle; i++){
            if(!pq.isEmpty()){
                int freq=pq.poll();
                if(freq>1){
                    temp.add(freq-1);
                }
            }
            time++;
            if(pq.isEmpty() && temp.isEmpty()){
                break;
            }
        }
        for(int i=0; i<temp.size(); i++){
            pq.add(temp.get(i));
        }
       }
       return time;
    }
}