class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int ans = nums[0];
        int cnt = 0;

        // nums=[1,2,3,2,2,2,5,4,2]
        // ans = 2

        for(int i = 0; i < n; i++){
            if(ans == nums[i]){
                cnt++;
            }else{
                cnt--;
            }
            if(cnt == 0){
                ans = nums[i];
                cnt = 1;
            }
        }
        return ans;
    }
}