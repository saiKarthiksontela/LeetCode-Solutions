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

        if(head == null || head.next == null)
            return head;

        ListNode x = head.next;
        ListNode prev = head;

        head = x;
        prev.next = x.next;
        x.next = prev;

        x = prev;

        while(x.next != null && x.next.next != null){
            ListNode temp = prev.next;
            x = temp.next;

            prev.next = x;
            temp.next = x.next;
            x.next = temp;

            x = temp;
            prev = x;
        }

        return head;

    }
}