class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i < s.length(); i++){
            char c = s.charAt(i);

            if((i&1) == 0){
                sb.append(c);
            } else {
                sb.append(shift(s.charAt(i-1), (c-'0')));
            }
        }

        return sb.toString();
    }

    private char shift(char c, int n){
        char res = c;

        for(int i=0; i <= n; i++){
            res = (char)(c + i);
        }

        return res;
    }
}