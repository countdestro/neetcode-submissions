class Solution {
    public int evalRPN(String[] tokens) 
    {
        
      Stack<Integer> s1=new Stack<>();
      for(int i=0;i<tokens.length;i++)
      {
        if(!(tokens[i].equals("+") || tokens[i].equals("-") ||
    tokens[i].equals("*") || tokens[i].equals("/")))
        {
           s1.push(Integer.parseInt(tokens[i]));
        }
        else
        if(tokens[i].equals("+"))
        {
            int sum;
            int num1=s1.pop();
            int num2=s1.pop();
            sum=num1+num2;
            s1.push(sum);
        }
        else
        if(tokens[i].equals("-"))
        {
            int s;
            int num1=s1.pop();
            int num2=s1.pop();
            s=num2-num1;
            s1.push(s);
        }
        else
        if(tokens[i].equals("*"))
        {
            int s;
            int num1=s1.pop();
            int num2=s1.pop();
            s=num2*num1;
            s1.push(s);
        }
        else
        if(tokens[i].equals("/"))
        {
            int s;
            int num1=s1.pop();
            int num2=s1.pop();
            s=num2/num1;
            s1.push(s);
        }

      } 
      return s1.pop();  
    }
}
