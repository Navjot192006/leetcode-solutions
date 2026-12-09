# Partition List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a linked list and a value `x`, partition it such that all nodes **less than** `x` come before nodes **greater than or equal** to `x`.

You should **preserve** the original relative order of the nodes in each of the two partitions.

 

**Example 1:**

```
Input: head = [1,4,3,2,5,2], x = 3
Output: [1,2,2,4,3,5]

```

**Example 2:**

```
Input: head = [2,1], x = 2
Output: [1,2]

```

 

**Constraints:**

- The number of nodes in the list is in the range [0, 200].
- -100 <= Node.val <= 100
- -200 <= x <= 200

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.1 MB (beats 81.56%)  
**Submitted:** 2026-12-09T17:05:10.117Z  

```java

class Solution {
    public ListNode partition(ListNode head, int x) {

        ListNode smallDummy = new ListNode(0);
        ListNode largeDummy = new ListNode(0);

        ListNode small = smallDummy;
        ListNode large = largeDummy;

        ListNode current = head;

        while (current != null) {

            if (current.val < x) {
                small.next = current;
                small = small.next;
            } 
            else {
                large.next = current;
                large = large.next;
            }

            current = current.next;
        }

        // Connect both lists
        large.next = null;
        small.next = largeDummy.next;

        return smallDummy.next;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/partition-list/)