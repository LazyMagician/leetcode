class Solution {
    public void rotate(int[] nums, int k) {
        
        int len = nums.length;
        int pivot = k%len;

        reverse(nums,0,len-pivot-1);
        reverse(nums,len-pivot,len-1);
        reverse(nums,0,len-1);

    }

    public void reverse(int[] nums,int l,int r){
        int tmp =0;
        while(l < r ){
            tmp = nums[l];
            nums[l] = nums[r];
            nums[r] = tmp;
            l++;
            r--;
        }
    }
}