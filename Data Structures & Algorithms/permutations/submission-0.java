class Solution 
{
    List<List<Integer>> res= new ArrayList<>();
    int[] num;
    boolean[] used;
    public List<List<Integer>> permute(int[] nums) 
    {
        num=nums;
        used=new boolean[nums.length];
        List<Integer> cur= new ArrayList<>();
        back(cur);
        return res;
    }
    public void back(List<Integer> cur)
    {
        
        if(cur.size()==num.length)
        {
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int i=0;i<num.length;i++)
        {
            if(!used[i])
            {
                cur.add(num[i]);
                used[i]=true;
                back(cur);
                cur.remove(cur.size()-1);
                used[i]=false;
            }
        }
      
    }
}
