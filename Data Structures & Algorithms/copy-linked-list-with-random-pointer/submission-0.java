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

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node,Node> hmp=new HashMap<>();
        hmp.put(null,null);
        Node curr=head;
        while(curr!=null){
            Node copy=new Node(curr.val);
            hmp.put(curr,copy);
            curr=curr.next;
        }
        curr=head;
        while(curr!=null){
            Node copy=hmp.get(curr);
            copy.next=hmp.get(curr.next);
            copy.random=hmp.get(curr.random);
            curr=curr.next;
        }
        return hmp.get(head);
    }
}
