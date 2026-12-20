class Solution {
    public ListNode reverseList(ListNode head) {
        // base case
        if(head==null||head.next==null){
            return head;
        }
        ListNode newhead=reverseList(head.next);
        head.next.next=head;
        head.next=null;

        return newhead;
    }
}





