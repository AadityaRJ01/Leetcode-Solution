class Solution {
    public int firstMatchingIndex(String s) {
        int l=s.length();
        int i=0;
        while(i<l){
            if(s.charAt(i)==s.charAt(l-i-1)){
                return i;
            }
            i++;
        }
        return -1;
    }
}