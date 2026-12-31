// Last updated: 31/12/2026, 14:35:13
class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[nums.length];
        int i = 0;
        int j = n;
        int k =0;
        while(i<n &&j<nums.length){
            ans[k] = nums[i];
            k++;
            ans[k] = nums[j];
            k++;
            i++;
            j++;
        }
        return ans;
    }
}