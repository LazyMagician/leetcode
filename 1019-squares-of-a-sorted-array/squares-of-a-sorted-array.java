class Solution {
    public int[] sortedSquares(int[] nums) {
        int [] output = new int[nums.length];
        int l = 0 , r = nums.length-1,pos=nums.length-1;
        while( l <= r){
            if(nums[l]*nums[l] > nums[r]* nums[r]){
                output[pos] = nums[l]*nums[l]; 
                l++;
            }else{
                output[pos] = nums[r]*nums[r]; 
                r--;
            }
            pos--;
        }
        return output;
    }
}