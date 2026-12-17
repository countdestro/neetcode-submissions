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
class Solution {
    public ListNode insertionSortList(ListNode head) 
    {
        ArrayList<Integer> arr=new ArrayList<>();
        ListNode curr=head;
        while(curr!=null)
        {
            arr.add(curr.val);
            curr=curr.next;
        }
        Collections.sort(arr);
        int k=0;
        curr=head;
        while(curr!=null)
        {
            curr.val=arr.get(k++);
            curr=curr.next;
        }
        return head;
    }
}