class Solution {
    public int countPrimes(int n) {
        if (n < 3) return 0;

        int count = 1; 

        for (int i = 3; i < n; i += 2) {
            if (isPrime(i)) {
                count++;
            }
        }

        return count;
    }

    private boolean isPrime(int num) {
        if (num < 2) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;

        for (int d = 3; d * d <= num; d += 2) {

            if (num % d == 0) return false;
            
        }

        return true;
    }
}