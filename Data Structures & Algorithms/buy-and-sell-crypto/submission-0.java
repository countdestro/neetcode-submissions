class Solution 
{
    public int maxProfit(int[] prices) 
    {
        int minele=prices[0];
        int profit=0;
        for(int i=0;i<prices.length;i++)
        {
            minele=Math.min(minele,prices[i]);
            int sum=prices[i]-minele;
            profit=Math.max(profit,sum);
        }
        return profit;
    }
}
