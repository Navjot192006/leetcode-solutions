# Swapping Nodes in a Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given the `head` of a linked list, and an integer `k`.

Return *the head of the linked list after **swapping** the values of the *`kth` *node from the beginning and the *`kth` *node from the end (the list is **1-indexed**).*

 

**Example 1:**

```
Input: head = [1,2,3,4,5], k = 2
Output: [1,4,3,2,5]

```

**Example 2:**

```
Input: head = [7,9,6,6,7,8,3,0,9,5], k = 5
Output: [7,9,6,6,8,7,3,0,9,5]

```

 

**Constraints:**

- The number of nodes in the list is n.
- 1 <= k <= n <= 105
- 0 <= Node.val <= 100

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 117.8 MB (beats 85.97%)  
**Submitted:** 2026-12-10T14:09:20.222Z  

```java

class Solution {
    public ListNode swapNodes(ListNode head, int k) {

        // Step 1: Find the kth node from the beginning
        ListNode first = head;

        for (int i = 1; i < k; i++) {
            first = first.next;
        }

        // Step 2: Find the kth node from the end
        ListNode second = head;
        ListNode fast = first;

        while (fast.next != null) {
            fast = fast.next;
            second = second.next;
        }

        // Step 3: Swap the values
        int temp = first.val;
        first.val = second.val;
        second.val = temp;

        return head;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/)