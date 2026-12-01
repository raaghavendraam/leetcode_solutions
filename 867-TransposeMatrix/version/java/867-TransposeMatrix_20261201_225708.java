// Last updated: 01/12/2026, 22:57:08
1class Solution {
2     public int[][] transpose(int[][] a) {
3        int m= a.length,n=a[0].length;
4        int[][] ans  = new int[n][m];
5        for (int i = 0; i < m; i++) {
6            for (int j = 0; j < n; j++) {
7                ans[j][i] = a[i][j];
8            }
9        }
10        return ans;
11    }
12}