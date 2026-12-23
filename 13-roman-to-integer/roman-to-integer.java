class Solution {
    public int romanToInt(String s) {
        int sum = 0;
        Map<Character,Integer> charVsValue = new HashMap<>();
        charVsValue.put('I',1);
        charVsValue.put('V',5);
        charVsValue.put('X',10);
        charVsValue.put('L',50);
        charVsValue.put('C',100);
        charVsValue.put('D',500);
        charVsValue.put('M',1000);

        int len = s.length();
        // int sum = 0;
        for(int i=0;i<len;i++){
            char curr = s.charAt(i);
            if( i+1 <len &&  charVsValue.get(curr) < charVsValue.get(s.charAt(i+1))){
                sum -= charVsValue.get(curr);
            }else{
                sum += charVsValue.get(curr);
            }
        }

        return sum;

    }
}