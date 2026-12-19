class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String a="";
        for(String i:words){
            a+=i;
            if(s.equals(a))return true;
        }
        return false;
    }
}