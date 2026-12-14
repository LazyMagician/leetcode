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
                 int leftSum  = (i == 0) ? 0 : left[i - 1];
            int rightSum = (i == len - 1) ? 0 : right[i + 1];

            if (leftSum == rightSum) return i;
        }
        return -1;
        
    }
}