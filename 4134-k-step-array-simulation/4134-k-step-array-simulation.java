class Solution {
    public int[] simulateArray(int[] nums, int k) {
        for(int j=0;j<k;j++){
            int []prev=nums.clone();
            for(int i=0;i<nums.length;i++){
                int in=0;
                if(i-1>=0 && prev[i]>prev[i-1])in++;
                if(i+1<nums.length && prev[i]<=prev[i+1])in--;
                nums[i]+=in;
            }
        }
        return nums;
    }
}