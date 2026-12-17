class Solution {

    public int lastStoneWeight(int[] stones) 
    {
        PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++)
        {
            q.add(stones[i]);
        }
        int sum=q.poll();
        while(!q.isEmpty())
        {
           
            sum=sum-q.poll();
            q.add(sum);
            sum=q.poll();
           
        }
        return sum;

    }
}
