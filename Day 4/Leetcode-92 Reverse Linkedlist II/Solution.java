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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode beforeLeft = dummy;
        for (int position = 1; position < left; position++) {
            beforeLeft = beforeLeft.next;
        }

        ListNode leftNode = beforeLeft.next;
        ListNode rightNode = leftNode;
        for (int position = left; position < right; position++) {
            rightNode = rightNode.next;
        }
        ListNode afterRight = rightNode.next;

        ListNode previous = null;
        ListNode current = leftNode;
        while (current != afterRight) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }

        beforeLeft.next = rightNode;
        leftNode.next = afterRight;
        return dummy.next;
    }
}
