class Solution {
    public boolean isPalindrome(String s) 
    {
        char[] test = s.toLowerCase().toCharArray();
        int i=0,j=test.length-1;
        while(i<j)
        {
            if(!Character.isLetterOrDigit(test[i]))
            {
                i++;
            }
            else if(!Character.isLetterOrDigit(test[j]))
            {
                j--;
            }
            else if(test[i]!=test[j])
            {
                return false;
            }
            else
            {
            i++;
            j--;}
        }
        return true;

    }
}
