class Solution 
{
    public int lengthOfLongestSubstring(String s) 
    {
        char[] test=s.toCharArray();
        if(test.length == 0)
        {
            return 0;
        }
        int left=0;
        int right=1;
        int maxlen=1;
        HashSet<Character> set=new HashSet<>();
        set.add(test[left]);
        
        while(right<test.length)
        {
           
            if(set.contains(test[right]))
            {
                maxlen=Math.max(maxlen,right-left);
                set.remove(test[left]);
                left++;
                
            }
            else
            {
              set.add(test[right]);
              maxlen = Math.max(maxlen, right - left + 1);
              right++;
            }
        
            
        }
        return maxlen;
    }
}
