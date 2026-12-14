class Solution {
    public int pivotIndex(int[] nums) {
        
        int len =nums.length;
        int left[] = new int[len];
        int right[] = new int[len];

        if(nums.length == 1) return 0;
        left[0] = nums[0];
        for(int i=1;i<len;i++){
            left[i] = left[i-1]+nums[i];
        }

        right[len-1]=nums[len-1];
        for(int i=len-2;i>=0;i--){
            right[i] = right[i+1]+nums[i];
        }

        for(int i=0;i<len;i++){
            if(i == 0 && right[i+1] == 0)  return i;
            else if(i == len-1 && left[i-1] == 0) return i;
            else if( i-1>=0 && i+1 <len && left[i-1] == right[i+1]) return i;
        }
        return -1;
        
    }
}