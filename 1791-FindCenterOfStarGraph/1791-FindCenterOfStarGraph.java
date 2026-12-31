// Last updated: 31/12/2026, 13:58:27
class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];
        int c = edges[1][0];
        int d = edges[1][1];
        if(a==c||a==d) return a;
        return b;
    
    }
}