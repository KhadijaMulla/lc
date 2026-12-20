
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = null;
        ListNode tail = null;

        int z = 0;

        while(l1 != null || l2 != null || z != 0) {

            int sum = z;

            if(l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if(l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            z = sum / 10;

            ListNode newnode = new ListNode(sum % 10);

            if(head == null) {
                head = newnode;
                tail = newnode;
            }
            else {
                tail.next = newnode;
                tail = tail.next;
            }
        }

        return head;
    }
}
