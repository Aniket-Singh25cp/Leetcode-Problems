class Solution {
    public int minDeletion(String s, int k) {
        int hash[] = new int[26];
        for(char c : s.toCharArray()){
            hash[c - 'a']++;
        }
        int dist = 0;
        for(int x : hash){
            if(x > 0) dist++;
        }
        int d = dist - k;
        if(d <= 0) return 0;
        Arrays.sort(hash);
        int ans = 0;
        for (int i = 0; i < 26 && d > 0; i++) {
            if (hash[i] > 0) {
                ans += hash[i];
                d--;
            }
        }
        return ans;
    }
}