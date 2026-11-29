class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {
        int[] arr= new int[nums1.length+nums2.length+nums3.length];
        ArrayList<Integer> res= new ArrayList<>();
        for(int i=0; i<nums1.length; i++){
            arr[i]=nums1[i];
        }
        for(int i=0; i<nums2.length; i++){
            arr[nums1.length+i]=nums2[i];
        }
        for(int i=0; i<nums3.length; i++){
            arr[nums1.length+nums2.length+i]=nums3[i];
        }
        for(int i=0; i<arr.length; i++){
            int val=arr[i];
            boolean have1=chk(nums1, val);
            boolean have2=chk(nums2, val);
            boolean have3=chk(nums3, val);
            int count=(have1?1:0)+(have2?1:0)+(have3?1:0);
            if(count>=2 && !res.contains(val)){
                res.add(val);
            }
        }
        return res;
    }
    private boolean chk(int[] nums, int val){
        for(int i=0; i<nums.length; i++){
            if(nums[i]==val){
                return true;
            }
        }
        return false;
    }
}