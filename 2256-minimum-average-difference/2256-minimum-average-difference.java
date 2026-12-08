class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long total = 0, leftSum = 0, best = Long.MAX_VALUE;
        for(int x : nums) total += x;
        for(int i = 0; i < n; i++){
            leftSum += nums[i];
            long diff = Math.abs(leftSum / (i + 1) - (total - leftSum) / Math.max(n- i - 1, 1));
            if(diff < best){
                best = diff;
                ans = i;
            }
        }
        return ans;
    }
}