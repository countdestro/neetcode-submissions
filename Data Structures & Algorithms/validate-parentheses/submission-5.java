class Solution {
    public boolean isValid(String s) 
    {
        char[] test=s.toCharArray();
        if(test.length%2!=0)
        {
            return false;
        }
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<test.length;i++)
        {
            if(test[i]=='('||test[i]=='{'||test[i]=='[')
            {
                stack.push(test[i]);
            }
            if(stack.isEmpty())
            {
                return false;
            }
            switch(test[i])
            {
                case '}' : if(stack.pop()!='{'){return false;}
                            break;
                case ')' : if(stack.pop()!='('){return false;}
                            break;
                case ']' : if(stack.pop()!='['){return false;}
                            break;
                default:break;
            }
        }
        if(stack.isEmpty())
            {
                return true;
            }
            else
            {
                return false;
            }
    }
}
