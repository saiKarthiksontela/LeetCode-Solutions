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
    public ListNode swapPairs(ListNode head) {
        ListNode x = head, temp = null, prev = null;

        if(head == null || head.next == null)
            return head;
            // to handle first two nodes
            temp = x;
            x = x.next;
            head = x;
            temp.next = x.next;
            x.next = temp;

            x = temp;
        while(x.next !=  null && x.next.next != null){
            // to handle other nodes
            temp = x;
            prev = x.next;
            x = prev.next;

            temp.next = x;
            prev.next = x.next;
            x.next = prev;

            x = prev;
        }

        return head;
    }
}