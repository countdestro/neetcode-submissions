class Solution 
{
    List<List<Integer>> res=new ArrayList<>();
    int[] num;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
        Arrays.sort(candidates);
        num=candidates;
        List<Integer> cur= new ArrayList<>();
        back(target,0,cur);
        return res;
    }
    public void back(int target,int index,List<Integer> cur)
    {
        if(target==0)
        {
            res.add(new ArrayList<>(cur));
            return;
        }
        if(target<0 )
        {
            return;
        }
        for(int i = index; i < num.length; i++)
        {
            if(i > index && num[i] == num[i-1])
                continue;

            if(num[i] > target)
                break;

            cur.add(num[i]);
            back(target - num[i], i + 1, cur);
            cur.remove(cur.size()-1);
        }
    }
}
