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
        ListNode dummy = new ListNode(0,head);
        ListNode groupPrev = dummy;

        while(true){
            ListNode kth = getKthNode(groupPrev,k);
            if(kth==null) break ;

            ListNode groupNext = kth.next;
            ListNode curr = groupPrev.next;
            ListNode prev = kth.next;
            while(curr!=groupNext){
                ListNode currNext = curr.next;
                curr.next=prev;
                prev=curr;
                curr=currNext;  
            }
            ListNode tmp = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = tmp;
        }
        return dummy.next;
    }

    public ListNode getKthNode(ListNode head, int k){
        ListNode node = head;

        while(node!=null && k>0){
            node=node.next;
            k--;
        }
        return node;
    }
}
