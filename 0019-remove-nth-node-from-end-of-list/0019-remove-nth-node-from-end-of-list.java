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
        ListNode curr = head;
        int length = 0;
        while(curr!=null)
        {
            length++;
            curr = curr.next;
        }
        int node_pos = length - n;
        if(length == 1 || node_pos == 0)
            return head.next;
        curr = head;
        int count = 1;
        while(curr!=null)
        {
            if(count==node_pos)
                curr.next = curr.next.next;
            else
                curr = curr.next;
            count++;
        }
        return head;
    }
}