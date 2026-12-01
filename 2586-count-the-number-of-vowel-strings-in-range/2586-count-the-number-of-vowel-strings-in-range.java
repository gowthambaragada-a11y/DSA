class Solution {
    public int vowelStrings(String[] words, int left, int right) {
        int c=0;
        for(int i=left;i<=right;i++)if(h(words[i]))c++;
        return c;
    }
    boolean h(String s){
        char a=s.charAt(0),b=s.charAt(s.length()-1);
        return (a=='a'||a=='e'||a=='i'||a=='o'||a=='u')&&(b=='a'||b=='e'||b=='i'||b=='o'||b=='u');
    }
}