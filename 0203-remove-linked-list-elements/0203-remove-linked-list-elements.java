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
    public ListNode removeElements(ListNode head, int val) {
            ListNode x = head;
            ListNode dummy = new ListNode();
            dummy.next = head;
            ListNode prev = dummy;

            while(x != null){
                if(x.val == val)
                    prev.next = x.next;
                else
                    prev = x;
                x = x.next;
            }
            return dummy.next;
    }
}