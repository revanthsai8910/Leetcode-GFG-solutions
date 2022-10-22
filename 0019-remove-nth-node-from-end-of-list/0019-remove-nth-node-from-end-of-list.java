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
         int count=1;
    int size=0;
    ListNode temp=head;
    while(temp!=null)
    {temp=temp.next;
        size++;}
     temp=head;
    if(temp.next==null || size-n==0) return temp.next;
    
    while(count!=(size-n))
    {
        temp=temp.next;
        count++;
    } temp.next=temp.next.next;
    return head;
    }
}