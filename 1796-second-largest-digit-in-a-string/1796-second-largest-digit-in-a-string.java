class Solution {
    public int secondHighest(String s) {
        int l = -1;
        int sL = -1;
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                int x = c - '0';
                if(x > l){
                    sL = l;
                    l = x;
                }else if(x < l && x > sL){
                    sL = x;
                }
            }
        }
        return sL;
    }
}