// Last updated: 07/12/2026, 06:58:28
class Solution {
     public void swap(int[] a,int i,int j){
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
    public void reverse(int[] a,int lo,int hi){
        while(lo<=hi) {
            swap(a, lo, hi);
            lo++;
            hi--;
        }
    }
    public void nextPermutation(int[] a) {
        int idx = -1;
        int n = a.length;
        for (int i = n-1; i >0; i--) {
            if(a[i-1]<a[i]){
                idx = i-1;
                break;
            }
        }
        if(idx>=0){
        for (int i = n-1; i >idx; i--) {
            if(a[idx]<a[i]){
                swap(a,idx,i);
                break;
            }
        }}
        reverse(a,idx+1,n-1);

    }
}