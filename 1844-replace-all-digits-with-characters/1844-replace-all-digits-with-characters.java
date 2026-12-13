class Shift {
    public static char replace(char a,char b){
        int val = (a - 'a') + (b-'0');
        return (char) ('a' + (val%26));
    }
}
class Solution {
    public String replaceDigits(String s) {
        char[] c = s.toCharArray();
        for(int i=1;i<c.length;i+=2)
        {
            c[i]= Shift.replace(c[i-1],c[i]);
        }
        return new String(c);
    }
}