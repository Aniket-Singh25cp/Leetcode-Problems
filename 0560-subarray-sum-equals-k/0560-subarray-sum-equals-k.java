class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int sums = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for(int x : nums){
            sums += x;
            int target = sums - k;
            count += map.getOrDefault(target, 0);
            
            map.put(sums, map.getOrDefault(sums, 0) + 1);
        }
        return count;
    }
}