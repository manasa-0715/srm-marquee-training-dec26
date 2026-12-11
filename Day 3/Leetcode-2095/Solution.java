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
class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode previous = null;

        while (fast != null && fast.next != null) {
            previous = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        previous.next = slow.next;
        return head;
    }

    public ListNode deleteMiddleBruteForce(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        int middle = lengthLL(head) / 2;
        ListNode previous = head;
        for (int i = 1; i < middle; i++) {
            previous = previous.next;
        }

        previous.next = previous.next.next;
        return head;
    }

    private int lengthLL(ListNode head) {
        int length = 0;
        while (head != null) {
            length++;
            head = head.next;
        }
        return length;
    }
}
