class Solution 
{
    public int[][] kClosest(int[][] points, int k) 
    {
       PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(a[0], b[0])); 
       for(int i=0;i<points.length;i++)
       {
            double dis=Math.sqrt((points[i][0]*points[i][0])+points[i][1]*points[i][1]);
            pq.offer(new double[]{dis,i});
       }
       int[][] result=new int[k][2];
       for(int i=0;i<k;i++)
       {
            result[i][0]=points[(int)pq.peek()[1]][0];
             result[i][1]=points[(int)pq.peek()[1]][1];
             pq.poll();
       }
       return result;

    }
}
