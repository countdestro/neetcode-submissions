class Solution {
    List<List<Integer>> res = new ArrayList<>();
    int[] num;
    public List<List<Integer>> combinationSum(int[] nums, int target) 
    {
        num=nums;
        List<Integer> cur=new ArrayList<>();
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
        if(index == num.length || target < 0) {
            return;
        }
        cur.add(num[index]);
        back(target-num[index],index,cur);
        cur.remove(cur.size()-1);
        back(target,index+1,cur);
    }
}
