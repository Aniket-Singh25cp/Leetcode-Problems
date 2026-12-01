class Solution {
    public static long lcm(long a, long b){
        if(a == 0 || b == 0) return 0;
        return Math.abs((a / gcd(a, b)) * b);
    }
    private static long gcd(long a, long b){
        return b == 0 ? a : gcd(b, a % b);
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), bc = lcm(b, c), ac = lcm(a, c);
        long abc = lcm(ab, c);
        long left = 1, right = 2000000000L;
        while(left < right){
            long mid = left + (right - left) / 2;
            long count = mid / a + mid / b + mid / c - mid / ab - mid / bc - mid / ac + mid / abc;
            if(count < n){
                left = mid + 1;
            }else{
                right = mid;
            }
        }
        return (int)left;
    }
}