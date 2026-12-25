class Solution {
    public String longestCommonPrefix(String[] strs) {
        int ind =0;
        int maxLen = Integer.MAX_VALUE;
        int arrLen = strs.length;
        for(String s: strs){
            maxLen = Math.min(maxLen,s.length());
        }

        String longest = "";
        String curr ="";
        boolean canProceed = true; 
       
       for(int i=0;i<maxLen;i++){
        char c = strs[0].charAt(i);
        for(int j=1;j<arrLen;j++){
            if(strs[j].charAt(i) != c){
                canProceed = false;
                curr = "";
                break;
            }
        }
        if(canProceed)
            curr += c;
        if(curr.length() > longest.length()){
            longest = curr;
            System.out.println(longest);
        }

       }
       return longest;
    }
}