class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] allowed = new boolean[128][128];

        for (int i = 0; i < 128; i++) {
            allowed[i][i] = true;
        }

        for (char[] m : mappings) {
            allowed[m[0]][m[1]] = true;
        }

        int m = s.length();
        int n = sub.length();

        for (int i = 0; i <= m - n; i++) {
            boolean isMatch = true;

            for (int j = 0; j < n; j++) {

                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                if (!allowed[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }
            
            if (isMatch) return true;
        }

        return false;
    }
}