class Solution {
    public int firstUniqChar(String s) {
        Map<Character,Integer> charVsCount = new HashMap<>();
        for(char c:s.toCharArray()){
            charVsCount.compute(c,(k,v)-> v==null?1:v+1);
        }

        for(int i=0;i< s.length();i++){
            if(charVsCount.get(s.charAt(i)) == 1) return i;
        }
        return -1;
    }
}