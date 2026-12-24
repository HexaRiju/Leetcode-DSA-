class Solution {
    public int bulbSwitch(int n) {
        int L = 1, count = 0;
        long p = 1;
        while(p <= n){
            count++;
            L++;
            p = L * L;
        }
        return count;
    }
}