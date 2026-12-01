class Solution {
    public boolean isUgly(int n) {
        if(n <= 0) return false;
        if(n == 1) return true;

        for(int i=2; i <= 7; i++){
            if(n <= 1) break;

            while(isPrime(i)){
                if((n % i) == 0){
                    n = n / i;
                } else {
                    break;
                }
            }

            if(i == 7) return false;
        }

        return true;
    }

    private boolean isPrime(int n){
        if(n <= 1) return false;

        for(int i=2; i <= Math.sqrt(n); i++){
            if(n % i == 0) return false;
        }

        return true;
    } 
}