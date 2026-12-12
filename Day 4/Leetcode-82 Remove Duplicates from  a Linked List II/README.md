# LeetCode 82: Remove Duplicates from Sorted List II

Given a sorted linked list, remove every value that occurs more than once so only distinct values remain. The primary solution uses a dummy node and two pointers to skip duplicate runs in place. An alternate `LinkedHashMap` implementation is also included in `Solution.java`.

- Optimal approach: O(n) time, O(1) extra space
- Map approach: O(n) time, O(n) extra space
