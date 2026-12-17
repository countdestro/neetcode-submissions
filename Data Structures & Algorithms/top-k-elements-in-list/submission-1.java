class Solution 
{
    public int[] topKFrequent(int[] nums, int k) 
    {
        
     HashMap<Integer,Integer> map=new HashMap<>();
     for(int i=0;i<nums.length;i++)
     {
        if(map.containsKey(nums[i]))
        {
            map.put(nums[i],map.get(nums[i])+1);
        }
        else
        {
            map.put(nums[i],1);
        }
     }
     List<List<Integer>> bucket=new ArrayList<>();
     for(int i=0;i<=nums.length;i++)
     {
        bucket.add(new ArrayList<>());
     }
     for(int num:map.keySet())
     {
        int freq = map.get(num);
        bucket.get(freq).add(num);
     }
      int[] result = new int[k];
        int index = 0;

        for (int f = nums.length; f >= 1 && index < k; f--) {
            for (int num : bucket.get(f)) {
                result[index++] = num;

                if (index == k) {
                    break;
                }}}
                return result;
    }
    
}
    
