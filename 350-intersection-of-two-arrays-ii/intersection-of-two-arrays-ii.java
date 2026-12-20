class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer,Integer> nums1VsCount = new HashMap<>();

        for(int num:nums1){
            nums1VsCount.compute(num,(k,v)-> v==null?1:v+1);
        }

        List<Integer> list = new ArrayList<Integer>();
        for(int num:nums2){
            if(nums1VsCount.containsKey(num) && nums1VsCount.get(num)>0){
                list.add(num);
                nums1VsCount.merge(num,-1,Integer::sum);
            }
            if(nums1VsCount.containsKey(num) && nums1VsCount.get(num) == 0){
                nums1VsCount.remove(num);
            }
        }

        int [] res = list.stream().mapToInt(Integer::intValue).toArray();
        return res;
    }
}