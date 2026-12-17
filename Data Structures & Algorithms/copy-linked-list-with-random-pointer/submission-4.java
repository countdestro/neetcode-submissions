/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution 
{
    public Node copyRandomList(Node head) 
    {
        if(head==null)
        {
            return null;
        }
       
        HashMap<Node,Node> map=new HashMap<>();
        Node temp=head;

        while(temp!=null)
        {
            Node newnode=new Node(temp.val);
            map.put(temp,newnode);
            temp=temp.next;
        }
        for(Node key:map.keySet())
        {
            Node dum=map.get(key);
            dum.next=map.get(key.next);
            dum.random=map.get(key.random);
        }
        return map.get(head);
    }
}
