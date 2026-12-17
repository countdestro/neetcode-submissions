class Solution {
    public boolean searchMatrix(int[][] matrix, int target) 
    {
     int row=0;
     int right=matrix[0].length-1;
     int left=0;
     while(left<=right && row<matrix.length)
     {
        int k=(left+right)/2;
        if(matrix[row][right]<target)
        {
            row++;
        }
        else
        if(matrix[row][k]==target)
        {
            return true;
        }
        else
        if(matrix[row][k]>target)
        {
            right=k-1;
        }
        else
        if(matrix[row][k]<target)
        {
            left=k+1;
        }
     }
     return false;
    }
}
