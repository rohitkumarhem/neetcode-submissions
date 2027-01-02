class Solution {
    public int[] twoSum(int[] nums, int target) {

    int n = nums.length;

    int pair[][] = new int[n][2];

    for(int i=0;i<n;i++)
    {
        pair[i][0] = nums[i];
        pair[i][1] = i;
    }

    Arrays.sort(pair, (a,b) -> Integer.compare(a[0], b[0]));

    int l = 0, h = n-1;

    while(l < h)
    {
        int s = pair[l][0] + pair[h][0];

        if(s==target)
        {
            int idx1 = pair[l][1];
            int idx2 = pair[h][1];
          return new int[]{Math.min(idx1, idx2), Math.max(idx1, idx2)}; 
        }

        else if(s < target)
        {
            l++;
        }
        else
        {
            h--;
        }
    }

    return new int[]{-1, -1};

    }
}
