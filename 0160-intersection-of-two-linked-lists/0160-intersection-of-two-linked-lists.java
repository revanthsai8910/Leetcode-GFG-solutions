/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode acurr = headA;
        ListNode bcurr = headB;
        int lengtha = 0, lengthb = 0;
        while(acurr!=null)
        {
            lengtha++;
            acurr = acurr.next;
        }
        while(bcurr!=null)
        {
            lengthb++;
            bcurr = bcurr.next;
        }
        acurr = headA;
        bcurr = headB;
        if(lengtha > lengthb)
        {        
            for(int i=0;i<lengtha-lengthb;i++)
            {
                acurr = acurr.next;
                //System.out.println("inside loop: "+ acurr.val);
            }
            //System.out.println("acurr = "+ acurr.val);
        }
        if(lengthb > lengtha)
        {
            for(int i=0;i<lengthb - lengtha;i++)
                bcurr = bcurr.next;
            //System.out.println("bcurr = "+ bcurr.val);
        }
        while(acurr!=null && bcurr!=null)
        {
            if(acurr == bcurr)
                return acurr;
            acurr = acurr.next;
            bcurr = bcurr.next;
        }
        //System.out.println(lengtha+ " " + lengthb);
        //System.out.println(acurr.val + " " + bcurr.val);
        return null;
    }
}