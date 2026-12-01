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
        ListNode ptr=head;
        int l=0;
        while(ptr!=null){
            ptr=ptr.next;
            l++;
        }
        ListNode pt=head;
        int p=(l-n);
        int c=0;
        if(p==0) return head.next;
        if(head.next == null) return null;
        while(pt.next!=null && c<p-1){
            pt=pt.next;
            c++;
        }
        pt.next=pt.next.next;
        return head;
        
    }
}