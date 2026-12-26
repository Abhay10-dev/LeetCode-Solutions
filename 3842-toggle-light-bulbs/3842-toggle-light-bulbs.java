class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count = new int[101];
        List<Integer> res = new ArrayList<>();

        for(int bulb : bulbs){
            count[bulb]++;
        }

        for(int i=0; i < count.length; i++){
            if((count[i]&1) != 0 && count[i] != 0){
                res.add(i);
            }
        }

        return res;
    }
}