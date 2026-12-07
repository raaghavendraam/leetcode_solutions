// Last updated: 07/12/2026, 06:54:44
class Solution {
    public int countNegatives(int[][] a) {
        int ans = 0;
        for (int i = 0; i < a.length; i++) {
            int lo = 0;
            int hi = a[0].length-1;
            while (lo<=hi) {
                int mid = lo +(hi-lo)/2;
                if(a[i][mid]>=0){
                    lo = mid+1;
                }
                else {
                    if(mid-1>=0&&(a[i][mid-1]<0))
                            hi = mid-1;
                        
                    else{
                        ans += a[0].length-mid;
                        break;
                    }
                }
            }
        }
        return ans;
    }
}