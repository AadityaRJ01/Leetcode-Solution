class Solution {
    public int smallestEvenMultiple(int n) {
        int ans=n;
         while (ans % 2 != 0 || ans % n != 0) {
            ans++;
        }
        return ans;
    }
}