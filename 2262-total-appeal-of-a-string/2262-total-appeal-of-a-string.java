class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long total = 0;

        //-------------- Optimized O(n) -----------------------------//
        int[] lastSeen = new int[128];

        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            int prev = lastSeen[c];

            total = total + ((long) (i - prev) * (n - i));
            lastSeen[c] = i;
        }

        //-------------- Brute Force O(n^3) -------------------------//

        // for(int i=1; i <= n; i++){
        //     List<String> inner = new ArrayList<>();

        //     int left = 0;
        //     int right = left + i;

        //     while(left < n && right <= n){
        //         String sub = s.substring(left, right);
        //         inner.add(sub);

        //         left++;
        //         right++;
        //     }
            
        //     for (int j=0; j < inner.size(); j++) {
        //         Set<Character> set = new HashSet<>();
        //         String str = inner.get(j);

        //         for(int k=0; k < str.length(); k++){
        //             char c = str.charAt(k);

        //             if(set.add(c)){
        //                 total++;
        //             }
        //         }
        //     }
            
        // }  

        return total;
    }
}