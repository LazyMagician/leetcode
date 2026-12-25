class Solution {
    public String longestCommonPrefix(String[] strs) {
        int ind =0;
        int maxLen = Integer.MAX_VALUE;
        int arrLen = strs.length;
        for(String s: strs){
            maxLen = Math.min(maxLen,s.length());
        }

       
       for(int i=0;i<maxLen;i++){
        char c = strs[0].charAt(i);
        for(int j=1;j<arrLen;j++){
            if(strs[j].charAt(i) != c){
                return strs[j].substring(0,i);
            }
        }
       }
       return strs[0].substring(0,maxLen);
    }
}