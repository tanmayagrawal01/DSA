class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String w:words){

            for(char ch:w.toCharArray()){
                if(i==s.length()) return false;
                if(s.charAt(i)!=ch) return false;
                i++;
            }
            if(i==s.length()) return true;
        }
        
        return (i==s.length())?true:false;
    }
}