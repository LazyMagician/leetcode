class Solution {
    public void moveZeroes(int[] nums) {
        int i=0,j=1;

        while(i<nums.length){
            j = i+1;
            while(nums[i] == 0 && j<nums.length){
                nums[i]=nums[j];
                nums[j]=0;
                j++;
            }
            i++;
        }
    }
}