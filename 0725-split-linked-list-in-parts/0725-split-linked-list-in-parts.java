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

    int length(ListNode head){
        int l = 0;
        ListNode x = head;
        if(head == null)
            return l;
        while(x != null){
            l++;
            x = x.next;
        }
        return l;
    }
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] arr = new ListNode[k];

        int n = length(head);
        int size = n/k;
        int rem = n%k;
        ListNode x = head;
        ListNode root = head;
        int index = 0;

        while(index < k){

            if(root == null){
                arr[index++] = null;
                continue;
            }
            
            int partsize = size;
            if(rem > 0){
                partsize++;
                rem--;
            }
            x = root;
            while(partsize > 1){
                x = x.next;
                partsize--;
            }

            ListNode temp = x.next;
            x.next = null;

            arr[index++] = root;
            root = temp;


        }

        return arr;
    }
}