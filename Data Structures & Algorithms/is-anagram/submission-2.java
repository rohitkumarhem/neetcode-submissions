class Solution {
    public boolean isAnagram(String s, String t) {

     int slen = s.length();
     int tlen = t.length();

     if(slen!=tlen)
     return false;

     Map<Character, Integer> mp = new HashMap<>();

     for(int i=0;i<slen;i++)
     {
        mp.put(s.charAt(i), mp.getOrDefault(s.charAt(i), 0)+1);
        mp.put(t.charAt(i), mp.getOrDefault(t.charAt(i), 0)-1);
     }

     for(int val : mp.values())
     {
        if(val!=0)
        {
            return false;
        }
     }

     return true;
    }

}
