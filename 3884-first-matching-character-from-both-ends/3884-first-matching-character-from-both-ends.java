class Solution {
    public int firstMatchingIndex(String s) {
       int n = (s.length()+1)/2;
       for(int i=0;i<n;++i){
        if(s.charAt(i)==s.charAt(s.length()-1-i)){
            return i;
        }
       } 
       return -1;
    }
}