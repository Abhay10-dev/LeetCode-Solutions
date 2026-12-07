class Solution {
    public int minimumBuckets(String h) {

        int n = h.length();
        int i = 0;
        int numFoodBucket = 0;

        while(i < n){

            char c = h.charAt(i);

            if(c == 'H'){

                if(i + 1 < n && h.charAt(i+1) == '.'){

                    numFoodBucket++;
                    i += 2;

                } else if(i - 1 >= 0 && h.charAt(i-1) == '.'){
                    numFoodBucket++;
                } else {
                    return -1;
                }
                
            }

            i++;
        }

        return numFoodBucket;
    }
}