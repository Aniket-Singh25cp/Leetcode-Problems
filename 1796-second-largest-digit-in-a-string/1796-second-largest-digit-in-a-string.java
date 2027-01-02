class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> nums = new HashSet<>();
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                nums.add(c - '0');
            }
        }
        if(nums.size() < 2) return -1;
        int largest = Integer.MIN_VALUE;
        int slargest = Integer.MIN_VALUE;
        for(int x : nums){
            if(x > largest){
                slargest = largest;
                largest = x;
            }else if(x > slargest){
                slargest = x;
            }
        }
        return slargest;
    }
}