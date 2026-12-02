class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        Arrays.fill(res, 1);
        for (int i = 0, pre = 1, suf = 1; i < nums.length; pre *= nums[i], suf *= nums[nums.length - 1 - i], i++) {
            res[i] *= pre;
            res[nums.length - 1 - i] *= suf;
        }
        return res;
    }
}