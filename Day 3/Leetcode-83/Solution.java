/*
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
import java.util.HashSet;
import java.util.Set;

class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        Set<Integer> seen = new HashSet<>();
        ListNode previous = null;
        ListNode current = head;

        while (current != null) {
            if (seen.contains(current.val)) {
                previous.next = current.next;
            } else {
                seen.add(current.val);
                previous = current;
            }
            current = current.next;
        }

        return head;
    }

    public ListNode deleteDuplicatesBruteForce(ListNode head) {
        ListNode previous = head;

        while (previous != null) {
            ListNode current = previous;
            while (current.next != null) {
                if (previous.val == current.next.val) {
                    current.next = current.next.next;
                } else {
                    current = current.next;
                }
            }
            previous = previous.next;
        }

        return head;
    }
}
