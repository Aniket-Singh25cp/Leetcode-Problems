class Solution {
    public int romanToInt(String s) {
        Map<Character, Integer> val = Map.of(
        'I', 1, 'V', 5, 'X', 10, 'L', 50,
        'C', 100, 'D', 500, 'M', 1000
        );
        int ans = 0, i = 0;
        char[] n = s.toCharArray();
        while(i < n.length){
            int current = val.get(n[i]);
            if(i + 1 < n.length && current < val.get(n[i + 1])){
                ans -= current;
            }else{
                ans += current;
            }
            i++;
        }
        return ans;
    }
}