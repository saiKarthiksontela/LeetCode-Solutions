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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode l3 = new ListNode();
        ListNode z = l3;
        if(list1 == null && list2 == null)
            return l3.next;

        ListNode x = list1;
        ListNode y = list2;


        while(x != null || y != null){

            int val1 = (x != null)?x.val:Integer.MAX_VALUE;
            int val2 = (y != null)?y.val:Integer.MAX_VALUE;
            
            if(val1 <= val2){
                z.next = new ListNode(val1);
                z = z.next;
                if(x != null)
                    x = x.next;
            }
            else{
                z.next = new ListNode(val2);
                z = z.next;
                if(y != null)
                    y = y.next;
            }
        }

        return l3.next;
    }
}