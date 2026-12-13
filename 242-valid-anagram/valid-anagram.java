class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> charVsFreq = new HashMap<>();

        for(int i=0;i<s.length();i++){
            charVsFreq.compute(s.charAt(i),(k,v)-> v == null?1:++v);
        }

     

        for(int i=0;i<t.length();i++){
            if(charVsFreq.containsKey(t.charAt(i)) && charVsFreq.get(t.charAt(i)) >=1){
                charVsFreq.put(t.charAt(i),charVsFreq.get(t.charAt(i))-1);
            }else{
                System.out.println("1 "+i);
                return false;
            }
        }

        for(Character key : charVsFreq.keySet()){
            if(charVsFreq.get(key) !=0)
            return false;
        }
        return true;
    }
}