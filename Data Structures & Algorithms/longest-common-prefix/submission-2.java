class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        int f=0;
        String res = "";
    for(int i=0;i<strs[0].length();i++)
    {
         char ch1 = strs[0].charAt(i);
        for(int j=1;j<strs.length;j++)
        {
            if( i>=strs[j].length() ||  ch1 != strs[j].charAt(i))
            {
               f=1;
               break; 
            }
        }

        if(f==1)
        break;

        res+=strs[0].charAt(i);
    }

    return res;
       
    }
}