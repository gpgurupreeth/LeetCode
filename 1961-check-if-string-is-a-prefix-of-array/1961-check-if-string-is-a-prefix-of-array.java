class Solution {
    public boolean isPrefixString(String s, String[] words) {
        boolean res=false;
        StringBuilder iterate=new StringBuilder();
        for(int i=0;i<words.length;i++){
            iterate=iterate.append(words[i]);
            if(iterate.toString().equals(s)){
                return true;
            }
            if (iterate.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}