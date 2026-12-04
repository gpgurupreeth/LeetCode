class Solution {
    public int firstMatchingIndex(String s) {
        // if(s.length()%2!=0){
        //     return s.length()/2;
        // }
        int first=0;
        int last=s.length()-1;
        while(first<=last){
            if(s.charAt(first)==s.charAt(last)){
                return first;
            }
            first++;
            last--;
        }
        return -1;
    }
}