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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode curr=head;
        int count=0;
        while(curr!=null){
            count++;
            curr=curr.next;
        }
        int req=count-n;
        curr=head;
        count=0;
        if(req==0)
        head=head.next;
        else{
        while(curr!=null){
            count++;
            if(count==req){
                curr.next=curr.next.next;
            }
            else
            curr=curr.next;
        }
        }
        return head;
    }
}
