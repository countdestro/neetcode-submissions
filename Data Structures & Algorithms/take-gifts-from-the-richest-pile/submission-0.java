class Solution 
{
    public long pickGifts(int[] gifts, int k) 
    {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<gifts.length;i++)
        {
            pq.add(gifts[i]);
        }
        for(int i=0;i<k;i++)
        {
            int val=pq.poll();
            pq.add((int)Math.sqrt(val));
        }
        int sum=0;
        while(!pq.isEmpty())
        {
            sum+=pq.poll();
        }
        return sum;
    }
}