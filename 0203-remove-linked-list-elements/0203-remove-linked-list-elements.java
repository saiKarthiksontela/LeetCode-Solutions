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

        ListNode dummy = new ListNode();
        ListNode prev = dummy;
        dummy.next = head;

        ListNode x = head;
        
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