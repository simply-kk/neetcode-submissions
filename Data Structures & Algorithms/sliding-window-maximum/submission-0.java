class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> (b - a));
        int n = nums.length;
        int lo = 0;
        int hi = 0;
        int[] ans = new int[n - k + 1];
        int idx = 0;

        while(hi < n){
            pq.offer(nums[hi++]);
            if(pq.size() == k){
                ans[idx++] = pq.peek();
            }
            if(pq.size() > k){
                pq.remove(nums[lo++]);
                if(pq.size() == k){
                    ans[idx++] = pq.peek();
                }
            }
        }
        return ans;
    }
}
