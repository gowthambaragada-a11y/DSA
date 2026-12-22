class Solution {
    public int minDeletion(String s, int k) {
        int f[]=new int[26];
        for(char c:s.toCharArray())f[c-'a']++;
        PriorityQueue<Integer> a=new PriorityQueue<>();
        for(int i:f)if(i>0)a.offer(i);
        int ans=0;
        while(a.size()>k)ans+=a.poll();
        return ans;
    }
}