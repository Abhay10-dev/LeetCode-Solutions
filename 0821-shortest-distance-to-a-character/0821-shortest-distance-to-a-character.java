class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] ans = new int[n];
        int slow = 0;
        int prev = -n; 

        for (int fast = 0; fast < n; fast++) {

            if (s.charAt(fast) == c) {

                while (slow <= fast) {
                    ans[slow] = Math.min(slow - prev, fast - slow);
                    slow++;
                }
                prev = fast; 
            }
        }

        while (slow < n) {
            ans[slow] = slow - prev;
            slow++;
        }

        return ans;
    }
}