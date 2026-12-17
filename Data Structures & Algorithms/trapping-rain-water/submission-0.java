class Solution 
{
    public int trap(int[] height)
    {
           int maxl=0,maxr=0,sum=0;
           int left=0;
           int right=height.length-1;
           while(left<right)
           {
                maxl=Math.max(height[left],maxl);
                maxr=Math.max(height[right],maxr);
                if(maxl<maxr)
                {
                    sum+=maxl-height[left];
                    left++;
                }
                else
                {
                    sum+=maxr-height[right];
                    right--;
                }
           }
           return sum;
           

    }
}
