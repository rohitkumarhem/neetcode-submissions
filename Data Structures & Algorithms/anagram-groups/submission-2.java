class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

       Map<String, List<String>> mp = new HashMap<>();

       List<List<String>> res = new ArrayList<>();

       for(int i=0; i<strs.length;i++)
       {
         String str = strs[i];
         char[] ch = strs[i].toCharArray();

         Arrays.sort(ch);

         String temp = new String(ch);

         if(mp.containsKey(temp))
         {
            mp.get(temp).add(str); 
         }
         else
         {
            List<String> ls = new ArrayList<>();

            ls.add(str);
            mp.put(temp, ls);
         }
       }

       for(List<String> ls : mp.values())
       {
          res.add(ls);
       }

       return res;
       
    }
}
