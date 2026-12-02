class Solution {
    public int trailingZeroes(int n) {
        if(n == 0 || n == 1) return 0;

        int zeroCount = 0;

        while (n > 0) {
            n = n / 5;
            zeroCount = zeroCount + n;
        }

        return zeroCount;
    }
}