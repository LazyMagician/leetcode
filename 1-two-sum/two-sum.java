class Solution {
    public int[] twoSum(int[] nums, int target) {
       Map<Integer,Integer> numVsInd = new HashMap<>();

       for(int i=0;i<nums.length;i++){
         int next = target - nums[i];
         if( numVsInd.containsKey(next)){
            return new int[]{i,numVsInd.get(next)};
         }else{
            numVsInd.put(nums[i],i);
         }
       }
    return new int[]{-1,-1}; 
    }
}