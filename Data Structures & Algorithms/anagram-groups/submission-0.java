class Solution 
{
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        List<List<String>> result = new ArrayList<>();
        HashMap<String,Integer> map=new HashMap<>();
        String[] str = new String[strs.length];
        for(int i=0;i<strs.length;i++)
        {
            char[] test=strs[i].toCharArray();
            Arrays.sort(test);
            str[i]=new String(test);
        } 
        int pos=0;
        for(int i=0;i<strs.length;i++)
        {
            if(!map.containsKey(str[i]))
            {
                map.put(str[i],pos);
                result.add(new ArrayList<>());
                result.get(pos).add(strs[i]);
                pos++;
            }
            else
            {
                result.get(map.get(str[i])).add(strs[i]);
            }
        }  
        return result;  
    }
}
