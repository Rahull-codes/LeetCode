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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = 0  , i =0; 
        ListNode trav = head , prev = null;

        if(head == null || head.next == null) return null;

        while(trav != null){
            size++;
            trav = trav.next;
        }

        if(size < n) return null;
        if(size == n) return head.next;

        int till = size - n ;

        trav = head;
        
        while(trav.next !=  null && i < till ){
            prev = trav;
            trav = trav.next;
            i++;
        }

        prev.next = trav.next;

        return head;
    }
}