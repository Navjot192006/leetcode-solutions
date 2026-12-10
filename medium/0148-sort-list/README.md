# Sort List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list, return *the list after sorting it in **ascending order***.

 

**Example 1:**

```
Input: head = [4,2,1,3]
Output: [1,2,3,4]

```

**Example 2:**

```
Input: head = [-1,5,3,4,0]
Output: [-1,0,3,4,5]

```

**Example 3:**

```
Input: head = []
Output: []

```

 

**Constraints:**

- The number of nodes in the list is in the range [0, 5 * 104].
- -105 <= Node.val <= 105

 

**Follow up:** Can you sort the linked list in `O(n logn)` time and `O(1)` memory (i.e. constant space)?

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 95.34%)  
**Memory:** 58.8 MB (beats 75.29%)  
**Submitted:** 2026-12-10T14:08:42.834Z  

```java

class Solution {
    public ListNode sortList(ListNode head) {

        // Base case
        if (head == null || head.next == null) {
            return head;
        }

        // Step 1: Find the middle
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Split the list
        prev.next = null;

        // Step 3: Sort both halves
        ListNode left = sortList(head);
        ListNode right = sortList(slow);

        // Step 4: Merge both sorted halves
        return merge(left, right);
    }

    private ListNode merge(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                current.next = l1;
                l1 = l1.next;
            } else {
                current.next = l2;
                l2 = l2.next;
            }

            current = current.next;
        }

        if (l1 != null) {
            current.next = l1;
        } else {
            current.next = l2;
        }

        return dummy.next;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/sort-list/)