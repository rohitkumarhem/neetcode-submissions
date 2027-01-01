class Solution {
    public boolean canJump(int[] nums) {
        
        int i;
        int p = nums.length-1;

        for(i=nums.length-1;i>=0;i--)
        {
            if(i+nums[i]>=p)
            {
                p = i;
            }
        }

        if(p > 0)
        return false;

        return true;
    }
}
