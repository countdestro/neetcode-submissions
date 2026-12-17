class Solution {
    List<List<Integer>> res= new ArrayList<>();
    int[] num;
    public List<List<Integer>> subsets(int[] nums) 
    {
        num=nums;
        List<Integer> cur= new ArrayList<>();
        backtrack(0,cur);
        return res;
    }
    public void backtrack(int ind,List<Integer> cur)
    {
        if(ind==num.length)
        {
            res.add(new ArrayList<>(cur));
            return;
        }
        cur.add(num[ind]);
        backtrack(ind+1,cur);
        cur.remove(cur.size()-1);
        backtrack(ind+1,cur);
        
    }
}
