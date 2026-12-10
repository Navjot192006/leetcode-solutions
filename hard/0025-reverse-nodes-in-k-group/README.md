# Reverse Nodes in k-Group

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given the `head` of a linked list, reverse the nodes of the list `k` at a time, and return *the modified list*.

`k` is a positive integer and is less than or equal to the length of the linked list. If the number of nodes is not a multiple of `k` then left-out nodes, in the end, should remain as it is.

You may not alter the values in the list's nodes, only nodes themselves may be changed.

 

**Example 1:**

```
Input: head = [1,2,3,4,5], k = 2
Output: [2,1,4,3,5]

```

**Example 2:**

```
Input: head = [1,2,3,4,5], k = 3
Output: [3,2,1,4,5]

```

 

**Constraints:**

- The number of nodes in the list is n.
- 1 <= k <= n <= 5000
- 0 <= Node.val <= 1000

 

**Follow-up:** Can you solve the problem in `O(1)` extra memory space?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 41.68%)  
**Memory:** 46 MB (beats 25.09%)  
**Submitted:** 2026-12-10T14:11:20.759Z  

```java

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        if (head == null || k == 1) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode groupPrev = dummy;

        while (true) {

            // Step 1: Find the kth node
            ListNode kth = groupPrev;

            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }

            // Not enough nodes left
            if (kth == null) {
                break;
            }

            // Step 2: Store next group
            ListNode groupNext = kth.next;

            // Step 3: Reverse current group
            ListNode prev = groupNext;
            ListNode current = groupPrev.next;

            while (current != groupNext) {

                ListNode nextNode = current.next;

                current.next = prev;
                prev = current;
                current = nextNode;
            }

            // Step 4: Connect reversed group
            ListNode temp = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = temp;
        }

        return dummy.next;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/reverse-nodes-in-k-group/)