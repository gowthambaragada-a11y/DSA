class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        for(char c:s.toCharArray())if(0<=c-'0' && c-'0'<=9)if(!q.contains(c-'0'))q.add(c-'0');
        if(q.size()<=1)return -1;
        q.poll();
        return q.poll();
    }
}