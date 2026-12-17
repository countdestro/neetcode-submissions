class Solution {
    public boolean isAnagram(String s, String t) 
    {
        if(s.length() != t.length())
        {
            return false;
        }
        Hashtable<Character,Integer> s1=new Hashtable<>();
        Hashtable<Character,Integer> s2=new Hashtable<>();
        char[] ns1=s.toCharArray();
        char[] ns2=t.toCharArray();
        for(int i=0;i<ns1.length;i++)
        {
            if(s1.containsKey(ns1[i]))
            {
                s1.put(ns1[i],1+s1.get(ns1[i]));
            }
            else
            {
                s1.put(ns1[i],1);
            }
            if(s2.containsKey(ns2[i]))
            {
                s2.put(ns2[i],1+s2.get(ns2[i]));
            }
            else
            {
                 s2.put(ns2[i],1);
            }

        }
        if(s1.equals(s2))
        {
            return true;
        }
        else
        {
            return false;
        }

    }
}
