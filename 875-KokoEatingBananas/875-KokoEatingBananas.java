// Last updated: 07/12/2026, 06:55:24
class Solution {
     public int minEatingSpeed(int[] piles, int h) {
        int hi = -1,lo =1;
        int ans = 0;
        for (int ele : piles) hi = Math.max(ele, hi);
        while (lo<=hi) {
            int mid = lo +(hi-lo)/2;
            long count = 0;
            for (int ele : piles) {
                count+= (ele+mid-1)/mid;
            }
            if(count<=h) {
                ans = mid;
                hi = mid-1;
            }
            else lo = mid+1;
        }
        return ans;
    }
}