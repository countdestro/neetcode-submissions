class Solution 
{
    public int maxArea(int[] heights) 
    {
        int area=0;
        int left=0;
        int right=heights.length-1;
        while(left<right)
        {
            int v=Math.min(heights[left],heights[right])*Math.abs(left-right);
            area=Math.max(area,v);
            if(heights[left]<heights[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return area;
    }
}
