class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean [][]map=new boolean[128][128];
        for(int c=0;c<128;c++)map[c][c]=true;
        for(char []c:mappings)map[c[0]][c[1]]=true;
        int n=s.length(),m=sub.length();
        for(int i=0;i<=n-m;i++){
            int j=0;
            while(j<m && map[sub.charAt(j)][s.charAt(i+j)])j++;
            if(j==m)return true;
        }
        return false;
    }
}