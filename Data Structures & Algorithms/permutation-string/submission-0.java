class Solution {
    public boolean checkInclusion(String s1, String s2) 
    {
       HashMap<Character,Integer> map1 = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();

        if(s1.length() > s2.length())
            return false;

        for(int i = 0; i < s1.length(); i++)
        {
            map1.put(s1.charAt(i),
                map1.getOrDefault(s1.charAt(i), 0) + 1);
        }

        int l = 0, r = 0;

        while(r < s2.length())
        {
            map2.put(s2.charAt(r),
                map2.getOrDefault(s2.charAt(r), 0) + 1);

            if((r-l+1) > s1.length())
            {
                char ch = s2.charAt(l);

                map2.put(ch, map2.get(ch) - 1);

                if(map2.get(ch) == 0)
                    map2.remove(ch);

                l++;
            }

            if((r-l+1) == s1.length())
            {
                if(map1.equals(map2))
                    return true;
            }

            r++;
        }

        return false;
    }
}
