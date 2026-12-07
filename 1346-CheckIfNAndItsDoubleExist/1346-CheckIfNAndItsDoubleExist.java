// Last updated: 07/12/2026, 06:54:45
class Solution {
    public boolean checkIfExist(int[] a) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < a.length; i++)  map.put(a[i], i);
        for (int i = 0; i < a.length; i++) {
            if (map.containsKey(a[i] * 2) &&
                (a[i] != 0 || map.get(a[i]) != i)) {
                return true;
            }
        }
        return false;
    }
}