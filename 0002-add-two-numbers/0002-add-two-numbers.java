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
        
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        
        int carry = 0;
        while (l1 != null || l2 != null) {
            int v1 = l1 != null? l1.val : 0;
            int v2 = l2 != null? l2.val : 0;
            int sum = v1 + v2 + carry;
            int value = sum % 10;
            carry = sum >= 10? 1 : 0;
                                      
            if (l1 == null) {         
                l2.val = value;
                curr.next = l2;
            } else {
                l1.val = value;
                curr.next = l1;
            }
            
            curr = curr.next;
            l1 = l1 != null? l1.next : null;
            l2 = l2 != null? l2.next : null;
        }
        
        if (carry == 1) {
            curr.next = new ListNode(1);
        }
        
        return dummy.next;
    }
}