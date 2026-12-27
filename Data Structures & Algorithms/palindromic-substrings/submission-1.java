class Solution {
    public int countSubstrings(String s) {
        
        int n = s.length();
        int res = 0;
        
        for(int i=0;i<n;i++)
        {
         res += countUtil(s,i,i) + countUtil(s,i,i+1);
        }

        return res;
    }

    public int countUtil(String str, int l, int h)
    {
        int count=0, n = str.length();

        while(l>=0 && h<n && str.charAt(l)==str.charAt(h))
        {
            l--;
            h++;
            count++;
        }
        return count;
    }
}
