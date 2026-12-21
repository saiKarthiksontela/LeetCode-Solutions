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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode l3 = new ListNode();
        ListNode z = l3;
        ListNode x = l1;
        ListNode y = l2;
        int carry = 0;
        while(x != null || y != null){
            int val1 = (x != null)?x.val:0;
            int val2 = (y != null)?y.val:0;

            int sum = val1+val2+carry;
            z.next = new ListNode(sum % 10);
            z = z.next;
            carry = sum/10;

            if(x != null)
                x = x.next;
            if(y != null)
                y = y.next;
        }

        if(carry != 0)
            z.next = new ListNode(carry);
        return l3.next;
    }
}