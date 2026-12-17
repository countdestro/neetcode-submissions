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
    public void reorderList(ListNode head) 
    {
        if (head == null || head.next == null)
                return;
        Stack<ListNode> stack=new Stack<>();
        ListNode temp=head;
        int count=0;
        while(temp!=null)
        {
            stack.push(temp);
            temp=temp.next;
            count++;
        }
        temp=head;
        int len=count;
        while(count>(len/2))
        {
            ListNode nextNode = temp.next;
            ListNode last = stack.pop();
            temp.next = last;
            temp.next.next=nextNode;
            temp=temp.next.next;
            
            count--;
        }
        temp.next=null;
        
    }
}
