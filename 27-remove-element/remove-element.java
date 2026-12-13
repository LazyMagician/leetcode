class Solution {
    public int removeElement(int[] nums, int val) {
        
        int nonValInd = 0;

        for(int i=0;i<nums.length;i++){
            if(nums[i] != val && nonValInd <nums.length){
                nums[nonValInd] = nums[i];
                nonValInd++;
            }
        }
        return nonValInd;
    }
}