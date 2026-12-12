class Solution {
    public long maxProduct(int[] nums) {
        long max = 0, smax = 0;
        for(int num : nums){
            long abs = Math.abs((long) num);
            if(abs > max){
                smax = max;
                max = abs;
            }
            else if(abs > smax){
                smax = abs;
            }
        }
        return max * smax * (long)1e5;
    }
}