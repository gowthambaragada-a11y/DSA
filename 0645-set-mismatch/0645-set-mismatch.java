class Solution {
    public int[] findErrorNums(int[] nums) {
        Set<Integer> s=new HashSet<>();
        int d=-1,m=-1;
        for(int i:nums){
            if(s.contains(i))d=i;
            s.add(i);
        }
        for(int i=1;i<=nums.length;i++){
            if(!s.contains(i)){
                m=i;
                break;
            }
        }
        return new int[]{d,m};
    }
}