class Solution {
    public int secondHighest(String s) {
        Set<Integer> set = new HashSet<>();

        for(char c : s.toCharArray()){
            if(c >= '0' && c <= '9'){
                set.add(c-'0');
            }
        }

        int largest = Integer.MIN_VALUE;
        int secLargest = Integer.MIN_VALUE;

        for(int num : set){
            if(num > largest){
                secLargest = largest;
                largest = num;
            } else if(num > secLargest && num != largest){
                secLargest = num;
            }
        }

        return secLargest == Integer.MIN_VALUE ? -1 : secLargest;
    }
}