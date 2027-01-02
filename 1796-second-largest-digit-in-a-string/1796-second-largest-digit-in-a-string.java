class Solution {
    public int secondHighest(String s) {
        int a[] = new int[10];
        for(char c:s.toCharArray())
        {
            int val = c - '0';
            if(val>=0 && val<=9) a[val]++;
        }
        int ans = -1;
        int c=0;
        for(int i=9;i>=0;i--)
        {
            if(a[i]!=0)
            {
                c++;
                if(c==2) return i;
            } 
        }
        return -1;
    }
}