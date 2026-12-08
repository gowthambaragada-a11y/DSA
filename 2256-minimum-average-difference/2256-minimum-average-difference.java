class Solution {
    public int minimumAverageDifference(int[] nums) {
       long p=0,s=0;
       for(int i:nums)s+=i;
       long m=Integer.MAX_VALUE;
       int index=-1,n=nums.length;
       for(int i=0;i<n;i++){
        p+=nums[i];
        long f=p/(i+1);
        long se=0;
        if(i!=n-1)se=(s-p)/(n-i-1);
        long d=Math.abs(f-se);
        if(m>d){
            m=d;
            index=i;
        }
       }
       return index; 
    }
}