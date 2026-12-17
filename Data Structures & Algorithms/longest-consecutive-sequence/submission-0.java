class Solution 
{
    public int longestConsecutive(int[] nums) 
    {
        HashSet<Integer> set=new HashSet<>();
        int curmax=0;
        int max=0;
        
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }
        for(int num:set)
        {
            if(!set.contains(num-1))
            {
                curmax=1;
                int current=num;
        
            while(set.contains(current+1))
            {
                current++;
                curmax++;
            }
            }
            
            max=Math.max(curmax,max);
        }
        return max;
    }
}
