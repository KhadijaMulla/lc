
class Solution {
    ListNode head = null;
    ListNode tail = null;

    public void insertLast(int value) {
        ListNode node = new ListNode(value);

        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = tail.next;
        }
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        head = null;
        tail = null;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                insertLast(list1.val);
                list1 = list1.next;
            } else {
                insertLast(list2.val);
                list2 = list2.next;
            }
        }

        while (list1 != null) {
            insertLast(list1.val);
            list1 = list1.next;
        }

        while (list2 != null) {
            insertLast(list2.val);
            list2 = list2.next;
        }

        return head;
    }
}










































