class Solution {
    public void rotate(int[] nums, int k) {
        int len = nums.length;
        int pivot = k%len;
        
        rotate(nums,0,len-pivot-1);
        rotate(nums,len-pivot,len-1);
        rotate(nums,0,len-1);

    }

    public void rotate(int[] arr,int l,int r){
        int tmp = 0;
        while(l < r){
            tmp = arr[l];
            arr[l] = arr[r];
            arr[r] = tmp;
            l++;
            r--;
        }
    }
}