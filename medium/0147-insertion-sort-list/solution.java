
class Solution {
    public ListNode insertionSortList(ListNode head) {

        ListNode dummy = new ListNode(0);

        ListNode current = head;

        while (current != null) {

            ListNode nextNode = current.next;

            ListNode prev = dummy;

            // Find the correct position
            while (prev.next != null && prev.next.val < current.val) {
                prev = prev.next;
            }

            // Insert current node
            current.next = prev.next;
            prev.next = current;

            current = nextNode;
        }

        return dummy.next;
    }
}
