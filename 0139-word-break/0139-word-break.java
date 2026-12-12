class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        Boolean[] memo = new Boolean[s.length()];
        return helper(s, 0, dict, memo);
    }
    private boolean helper(String s, int start, Set<String> dict, Boolean[] memo) {
        if(start==s.length())return true;
        if(memo[start]!=null)return memo[start];
        for(int end=start+1;end<=s.length();end++){
            String currentWord=s.substring(start,end);
            if(dict.contains(currentWord) && helper(s,end,dict,memo))return memo[start]=true;
        }
        return memo[start]=false;
    }
}
