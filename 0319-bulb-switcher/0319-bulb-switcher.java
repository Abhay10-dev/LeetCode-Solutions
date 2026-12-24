class Solution {
    public int bulbSwitch(int n) {

        return (int) Math.sqrt(n);

        //------------ Brute Force O(n^2) ----------------//

        // int[] bulbs = new int[n];

        // Arrays.fill(bulbs, 0);

        // for(int i=1; i <= n; i++){
        //     int j = i - 1;
        //     while(j < n){
        //         if(bulbs[j] == 0){
        //             bulbs[j] = 1;
        //             j = j + i;
        //         } else {
        //             bulbs[j] = 0;
        //             j = j + i;
        //         }
        //     }
        // }

        // int count = 0;

        // for(int i=0; i < n; i++){
        //     if(bulbs[i] == 1) count++;
        // }

        // return count;
    }
}