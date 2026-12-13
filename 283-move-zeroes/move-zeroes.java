class Solution {
    public void moveZeroes(int[] nums) {
        int countZero = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] ==0){
                countZero++;
            }               
        }
        int j=1;
        for(int i=0;i<nums.length;i++){
            j = i+1;
            while(nums[i] == 0 && j< nums.length){
                nums[i] = nums[j];
                nums[j] = 0;
                j++;
            }
            // for(int k=0;k<nums.length;k++){
            //     System.out.print(nums[k]+", ");
            // }
            // System.out.println();
        }
    }
}