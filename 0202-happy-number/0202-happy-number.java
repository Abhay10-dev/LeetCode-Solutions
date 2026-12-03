class Solution {
    public boolean isHappy(int n) {
        if(n == 1) return true;

        Set<Integer> seen = new HashSet<>();

        while(n != 1 && !seen.contains(n)){
            seen.add(n);
            n = squareSum(n);
        }

        return n == 1;
    }

    private int squareSum(int n){
        int sum = 0;
        
        while(n >= 1){
            int digit = n % 10;

            sum = sum + (digit * digit);

            n = n / 10;
        }

        return sum;
    }
}