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
        
        int tmp = 0;
        ListNode p = l1;
        ListNode prev = p;

        while (p != null) {
            int sum  = tmp + p.val + (l2 == null ? 0: l2.val);
            tmp = sum / 10;
            p.val = sum % 10;
            prev = p;
            p = p.next;
            if (p == null && l2 != null) {
                prev.next = l2.next;
                p = l2.next;
                l2 = null;
            }
            if (l2 != null) l2 = l2.next;
        }
        if (tmp != 0) prev.next = new ListNode(tmp);
        return l1;
    }
}