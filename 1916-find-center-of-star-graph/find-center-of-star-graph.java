class Solution {
    public int findCenter(int[][] edges) {
        int i=edges[0][0];
        int j=edges[0][1];
        if(edges[1][0]==i || edges[1][0]==j) return edges[1][0];
        else return edges[1][1];
    }
}