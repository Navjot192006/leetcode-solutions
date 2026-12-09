# Reorder List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given the head of a singly linked-list. The list can be represented as:

```
L0 → L1 → … → Ln - 1 → Ln

```

*Reorder the list to be on the following form:*

```
L0 → Ln → L1 → Ln - 1 → L2 → Ln - 2 → …

```

You may not modify the values in the list's nodes. Only nodes themselves may be changed.

 

**Example 1:**

```
Input: head = [1,2,3,4]
Output: [1,4,2,3]

```

**Example 2:**

```
Input: head = [1,2,3,4,5]
Output: [1,5,2,4,3]

```

 

**Constraints:**

- The number of nodes in the list is in the range [1, 5 * 104].
- 1 <= Node.val <= 1000

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 93.79%)  
**Memory:** 47.4 MB (beats 99.95%)  
**Submitted:** 2026-12-09T17:06:27.201Z  

```java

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

```

---

[View on LeetCode](https://leetcode.com/problems/reorder-list/)