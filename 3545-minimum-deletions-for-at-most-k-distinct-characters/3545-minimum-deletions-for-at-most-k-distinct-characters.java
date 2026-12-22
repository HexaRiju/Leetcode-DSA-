class Solution {
    public int minDeletion(String s, int k) {
        if(s.length() <= k)
            return 0;
        int[] frq = new int[26];
        int count = 0, res = 0; 
        for(int i = 0; i < s.length(); i++){
            int index = s.charAt(i) - 'a';
            if(frq[index] == 0)
                count++;
            frq[index]++;
        }
        if(count <= k)
            return 0;
        Arrays.sort(frq);
        for(int i = 0; i < 26; i++){
            if(frq[i] != 0){
                res += frq[i];
                count--;
            }
            if(count == k)
                break;
        }
        return res;
    }
}