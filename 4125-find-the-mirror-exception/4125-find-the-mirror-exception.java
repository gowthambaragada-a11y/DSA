class Solution {
    public int findMirrorException(int[] nums) {
        for(int x:nums)if(!h(re(x),nums))return x;
        return -1;
    }
    boolean h(int n,int []nums){
        for(int x:nums)if(x==n)return true;
        return false;
    }
    int re(int n){
        int s=0;
        while(n>0){
            s=s*10+n%10;
            n/=10;
        }
        return s;
    }
}