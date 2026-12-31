class Solution {
    public int findCenter(int[][] edges) {
        Set<Integer> set = new HashSet<>();
        int centerIs = 0;

        for(int i=0; i < edges.length; i++){
            for(int j=0; j < edges[i].length; j++){
                if(!set.contains(edges[i][j])){
                    set.add(edges[i][j]);
                } else {
                    centerIs = edges[i][j];
                }
            }
        }

        return centerIs;
    }
}