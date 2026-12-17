class Solution 
{
    public boolean isCircularSentence(String sentence) 
    {
      int l,r;
      for(int i=0;i<sentence.length();i++)
      {
        if(!Character.isLetter(sentence.charAt(i)) &&
i != 0 &&
i != sentence.length() - 1)
        {
            l=i-1;
            r=i+1;
            if(sentence.charAt(l)!=sentence.charAt(r))
            {
                return false;
            }
        }
       
      }
       if(sentence.charAt(0)!=sentence.charAt(sentence.length()-1))
        {
            return false;
        }    
      return true;
    }
}
