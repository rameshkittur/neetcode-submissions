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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null || lists.length==0) return null;

        while(lists.length>1){
            List<ListNode> mergedList = new ArrayList<>();
            for(int i=0;i<lists.length;i+=2){
                ListNode head1 = lists[i];
                ListNode head2 = (i+1<lists.length) ? lists[i+1] : null;
                mergedList.add(mergeTwoList(head1,head2));
            }
            lists=mergedList.toArray(new ListNode[0]);
        }
        return lists[0];
    }

    private ListNode mergeTwoList(ListNode head1, ListNode head2){
        ListNode temp1=head1;
        ListNode temp2=head2;

        ListNode dummy = new ListNode(0);
        ListNode temp3 = dummy;

        while(temp1!=null && temp2!=null){
            if(temp1.val<temp2.val){
                temp3.next=temp1;
                temp3=temp3.next;
                temp1=temp1.next;
            } else {
                temp3.next=temp2;
                temp3=temp3.next;
                temp2=temp2.next;
            }
        }

        while(temp1!=null){
                temp3.next=temp1;
                temp3=temp3.next;
                temp1=temp1.next;
        }

        while(temp2!=null){
                temp3.next=temp2;
                temp3=temp3.next;
                temp2=temp2.next;
        }

        return dummy.next;
    }
}
