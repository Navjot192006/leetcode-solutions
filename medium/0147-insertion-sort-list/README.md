# Insertion Sort List

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `head` of a singly linked list, sort the list using **insertion sort**, and return *the sorted list's head*.

The steps of the **insertion sort** algorithm:

- Insertion sort iterates, consuming one input element each repetition and growing a sorted output list.
- At each iteration, insertion sort removes one element from the input data, finds the location it belongs within the sorted list and inserts it there.
- It repeats until no input elements remain.

The following is a graphical example of the insertion sort algorithm. The partially sorted list (black) initially contains only the first element in the list. One element (red) is removed from the input data and inserted in-place into the sorted list with each iteration.

 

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

 

**Constraints:**

- The number of nodes in the list is in the range [1, 5000].
- -5000 <= Node.val <= 5000

## Solution

**Language:** Java  
**Runtime:** 21 ms (beats 12.05%)  
**Memory:** 45.3 MB (beats 97.24%)  
**Submitted:** 2026-12-10T14:08:09.058Z  

```java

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

```

---

[View on LeetCode](https://leetcode.com/problems/insertion-sort-list/)