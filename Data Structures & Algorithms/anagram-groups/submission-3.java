class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> res = new HashMap<>();

        for(String str : strs)
        {
            int []freq = new int[26];

            for(char ch : str.toCharArray())
            {
                freq[ch-'a']++;
            }

            StringBuilder builder = new StringBuilder();

            for(int x : freq)
            {
                builder.append('#').append(x);
            }

            String key = builder.toString();

            res.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(res.values());
    }
}
