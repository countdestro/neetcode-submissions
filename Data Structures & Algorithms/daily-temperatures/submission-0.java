class Solution {
    public int[] dailyTemperatures(int[] temperatures) 
    {
        int[] result=new int[temperatures.length];
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<temperatures.length;i++)
        {
            if(stack.isEmpty())
            {
                stack.push(i);
            }
            else
            if(temperatures[i]>temperatures[stack.peek()])
            {
                while(temperatures[i]>temperatures[stack.peek()])
                {
                    result[stack.peek()]=i-stack.peek();
                    stack.pop();
                    if(stack.isEmpty())
                    {
                        break;
                    }
                }
            }
            
            
                stack.push(i);
            
        }
        return result;
    }
}
