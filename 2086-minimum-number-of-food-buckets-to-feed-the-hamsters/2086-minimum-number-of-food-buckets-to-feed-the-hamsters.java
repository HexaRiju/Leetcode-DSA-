class Solution {
    public int minimumBuckets(String hamsters) {
        int res = 0;
        if(hamsters.equals("."))
            return 0;
        if(hamsters.equals("H"))
            return -1;
        char[] ch = hamsters.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (i == 0 && ch[i] == 'H' && ch[i + 1] != '.')
                return -1;
            else if (i == ch.length - 1 && ch[i] == 'H' && ch[i - 1] != '.')
                return -1;
            else if (i != 0 && i != ch.length - 1 && ch[i] == 'H' && ch[i - 1] != '.' && ch[i + 1] != '.')
                return -1;
        }
        for (int i = 1; i < ch.length - 1; i++) {
            if (ch[i] == '.') {
                if (ch[i - 1] == 'H' && ch[i + 1] == 'H') {
                    res++;
                    ch[i - 1] = 'E';
                    ch[i + 1] = 'E';
                }
            }
        }
        for (int i = 0; i < ch.length; i++) {
            if (i == 0 && ch[i] == '.' && ch[i + 1] == 'H') {
                res++;
                ch[i + 1] = 'E';
            } else if (i == ch.length - 1 && ch[i] == '.' && ch[i - 1] == 'H') {
                res++;
                ch[i - 1] = 'E';
            } else if (i != 0 && i != ch.length - 1 && ch[i] == '.' && (ch[i + 1] == 'H' || ch[i - 1] == 'H')) {
                res++;
                if (ch[i + 1] == 'H')
                    ch[i + 1] = 'E';
                else
                    ch[i - 1] = 'E';
            }
        }
        return res;
    }
}