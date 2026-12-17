class Solution 
{
    public List<List<Integer>> threeSum(int[] nums)
    {
       Arrays.sort(nums);
       List<List<Integer>> list=new ArrayList<>();
       for(int k=0;k<nums.length-2;k++)
       {
         if (k > 0 && nums[k] == nums[k - 1])
                continue;

            int left = k + 1;
            int right = nums.length - 1;
            while(left<right)
            {
                int sum=nums[k]+nums[left]+nums[right];
                if(sum==0)
                {
                     list.add(Arrays.asList(nums[k], nums[left], nums[right]));
                     left++;
                     right--;
                    
                    while (left < right &&
                           nums[left] == nums[left - 1])
                        left++;

                    while (left < right &&
                           nums[right] == nums[right + 1])
                        right--;

                }
                else if (sum < 0) {
                    left++;
                }
                else {
                    right--;
                }
            }
       }
       return list;
    }
}
