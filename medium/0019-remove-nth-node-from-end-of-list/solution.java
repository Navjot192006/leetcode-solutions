
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // Step 1: Create dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Step 2: Initialize two pointers
        ListNode fast = dummy;
        ListNode slow = dummy;

        // Step 3: Move fast pointer n+1 steps
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // Step 4: Move both pointers
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // Step 5: Remove the required node
        slow.next = slow.next.next;

        return dummy.next;
    }
}
