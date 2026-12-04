class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;
        int lo = 0;
        int hi = n - 1;
        int[] ans = new int[2];

        while(lo < hi){
            int sm = (numbers[lo] + numbers[hi]);
            if(sm == target){
                ans[0] = lo + 1;
                ans[1] = hi + 1;
                break;
            }else if(sm > target){
                hi--;
            }else if(sm < target){
                lo++;
            }
        }
        return ans;
    }
}
