class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String strs="";
        for(int i=0;i<words.length;i++){
            strs+=words[i];
            if(strs.equals(s)){
                return true;
            }
            if(strs.length()>s.length()){
                return false;
            }
        }
        return false;
    }
}