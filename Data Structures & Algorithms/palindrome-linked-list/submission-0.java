/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution 
{
    public boolean isPalindrome(ListNode head) 
    {
        ListNode temp=head;
        Stack<ListNode> stack=new Stack<>();
        int count=0;
        while(temp!=null)
        {
            stack.push(temp);
            count++;
            temp=temp.next;
        }
        int len=count;
         temp=head;
        while(count>len/2)
        {
            if(stack.pop().val!=temp.val)
            {
                return false;
            }
            temp=temp.next;
            count--;
        }
        return true;
    }
}