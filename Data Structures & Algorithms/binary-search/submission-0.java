class Solution {
    public int search(int[] nums, int target) 
    {
       int left=0;
       int right=nums.length-1;
       while(left<=right)
       {
         int k=(left+right)/2;
          if (nums[k] == target) {
                return k;
            } else if (nums[k] > target) {
                right = k - 1;
            } else {
                left = k + 1;
            }
       }
       return -1;
    }
}
