class Solution {
    public int removeElement(int[] nums, int val) {
        // [0,1,2,2,3,0,4,2]
        // [0,1,3,0,4,_,_,_]
        int n = nums.length;
        int idx = 0;

        for(int i = 0; i < n; i++){
            if(nums[i] != val){
                nums[idx++] = nums[i];
            }
        }
        return idx;
    }
}