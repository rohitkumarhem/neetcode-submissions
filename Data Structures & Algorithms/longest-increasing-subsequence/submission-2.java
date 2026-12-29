class Solution {
    public int lengthOfLIS(int[] nums) {
        
        int n = nums.length;

        List<Integer> ls = new ArrayList<>();

        ls.add(nums[0]);

        for(int i=1;i<n;i++)
        {
            if(ls.get(ls.size()-1) < nums[i])
            {
                ls.add(nums[i]);
            }
            else
            {
                int l = lowerBound(ls, nums[i]);
                ls.set(l, nums[i]);
            }
        }
        return ls.size();
    }

    int lowerBound(List<Integer> ls,int target)
    {
        int low = 0;
        int high = ls.size()-1;

        while(low<=high)
        {
            int m = low + (high-low)/2;

            if(ls.get(m)==target)
            {
                return m;
            }
            else if(ls.get(m) < target)
            {
                low = m+1;
            }
            else
            {
                high = m-1;
            }
        }

        return low;
    }
}
