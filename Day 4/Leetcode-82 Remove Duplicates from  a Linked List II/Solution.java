import java.util.LinkedHashMap;
import java.util.Map;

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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previousDistinct = dummy;
        ListNode current = head;

        while (current != null) {
            if (current.next != null && current.val == current.next.val) {
                int duplicateValue = current.val;
                while (current != null && current.val == duplicateValue) {
                    current = current.next;
                }
                previousDistinct.next = current;
            } else {
                previousDistinct = current;
                current = current.next;
            }
        }

        return dummy.next;
    }

    public ListNode deleteDuplicatesUsingMap(ListNode head) {
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        ListNode current = head;
        while (current != null) {
            counts.put(current.val, counts.getOrDefault(current.val, 0) + 1);
            current = current.next;
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                tail.next = new ListNode(entry.getKey());
                tail = tail.next;
            }
        }
        return dummy.next;
    }
}
