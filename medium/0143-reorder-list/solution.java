
class Solution {
    public void reorderList(ListNode head) {

        if (head == null || head.next == null) {
            return;
        }

        // Step 1: Find the middle of the list
        ListNode slow = head;
        ListNode fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse the second half
        ListNode prev = null;
        ListNode current = slow.next;

        slow.next = null;

        while (current != null) {
            ListNode nextNode = current.next;

            current.next = prev;
            prev = current;
            current = nextNode;
        }

        // Step 3: Merge both halves
        ListNode first = head;
        ListNode second = prev;

        while (second != null) {

            ListNode nextFirst = first.next;
            ListNode nextSecond = second.next;

            first.next = second;
            second.next = nextFirst;

            first = nextFirst;
            second = nextSecond;
        }
    }
}
