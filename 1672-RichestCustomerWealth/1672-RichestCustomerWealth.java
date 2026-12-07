// Last updated: 07/12/2026, 06:54:25
class Solution {
    public int maximumWealth(int[][] a) {
        int m = a.length;
        int n = a[0].length;
        int max = 0;
        for (int i = 0; i < m; i++) {
            int sum =0;
            for (int j = 0; j < n; j++) {
                sum+=a[i][j];
            }
            max = Math.max(max,sum);
        }
        return max;
    }
}