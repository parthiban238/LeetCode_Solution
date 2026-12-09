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
    public ListNode reverseKGroup(ListNode head, int k) {
        // if(head==null||k==1){
        //     return head;
        // }

        ListNode t1=head;
        for(int i=0;i<k; i++){
            if(t1==null) return head;
            t1=t1.next;
        }
        ListNode d=reverseKGroup(t1,k);
        ListNode t=head;        
         for(int i=0;i<k;i++){
            ListNode temp=t.next;
            t.next=d;
            d=t;
            t=temp;
        }
        return d;
        
    }
}