class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean []a=new boolean[101];
        Arrays.fill(a,false);
        for(int i:bulbs){
            if(a[i])a[i]=false;
            else a[i]=true;
        }
        List<Integer>ans=new LinkedList<>();
        for(int i=0;i<101;i++)if(a[i])ans.add(i);
        return ans;
    }
}