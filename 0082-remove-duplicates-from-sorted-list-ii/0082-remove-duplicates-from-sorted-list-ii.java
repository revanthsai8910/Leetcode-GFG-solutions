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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head,prev = null;
        
        while(curr!=null && curr.next!=null)
        {
            if(curr.val == curr.next.val)
            {
                if(curr==head)
                {
                    int temp = curr.val;
                    while(curr!=null && curr.val==temp)
                    {
                        curr = curr.next;
                        head = head.next;
                    }
                }
                else
                {
                    int temp  = curr.val;
                    ListNode tempcurr = curr;
                    while(tempcurr!=null)
                    {
                        if(tempcurr.val!=temp)
                            break;
                        else
                            tempcurr = tempcurr.next;
                    }
                    prev.next = tempcurr;
                    curr = tempcurr;
                }
            }
            else
            {
                prev = curr;
                curr = curr.next;
            }
        }
        return head;
    }
}