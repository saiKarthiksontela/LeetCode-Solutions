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
    public ListNode oddEvenList(ListNode head) {
        ListNode l3 = new ListNode();
        ListNode z = l3;

        if(head == null)
            return l3.next;

        ListNode slow = head;
        ListNode fast = head.next;

        while(slow != null && slow.next != null){
            z.next = new ListNode(slow.val);
            z = z.next;
            slow = slow.next.next;
        }
        if(slow != null){
            z.next = new ListNode(slow.val);
            z = z.next;
        }

        while(fast != null && fast.next != null){
            z.next = new ListNode(fast.val);
            z = z.next;
            fast = fast.next.next;
        }
        if(fast != null){
            z.next = new ListNode(fast.val);
            z = z.next;
        }

        return l3.next;
    }
}