class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();

        if(s == null || n == 0) return -1;

        for(int i=0; i < n; i++){
            int left = s.charAt(i);
            int right = s.charAt(n-i-1);

            if(left == right) return i;
        }

        return -1;
    }
}