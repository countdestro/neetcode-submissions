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
    public ListNode removeNthFromEnd(ListNode head, int n) 
    {
        if(head==null||head.next==null)
        {
            return null;
        }
       ListNode dummy = new ListNode(0);
            dummy.next = head;
        ListNode slow=dummy;
        ListNode fast=dummy;
        for(int i=0;i<n;i++)
        {
            fast=fast.next;
        }
        int count=n;
        while(fast!=null)
        {
            if(fast.next==null)
            {
                slow.next=slow.next.next;
                fast=fast.next;
            }
            else
            {
                slow=slow.next;
                fast=fast.next;
            }
        }
       
        return dummy.next;
    }
}
