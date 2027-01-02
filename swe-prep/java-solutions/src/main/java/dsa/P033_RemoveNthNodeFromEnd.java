package dsa;

// LC 19 — Remove Nth Node From End of List
// Accepted on LeetCode (2027-01-02) — solved solo, zero hints!
// Time: O(N) (two passes) | Space: O(1)
// Recode-B improvements (2027-01-04):
//   1. Use `ListNode temp = head;` instead of `new ListNode(head.val, head.next)` (avoids extra copy + NPE if head == null).
//   2. Guard `if (head == null || n <= 0) return head;`.
//   3. Use a sentinel `dummy = new ListNode(0, head)` so head/middle/tail collapse into one `prev.next = prev.next.next`.
//   4. Follow-up: do it in ONE pass with two pointers (`fast` n steps ahead of `slow`).
public class P033_RemoveNthNodeFromEnd {

    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = new ListNode(head.val, head.next);
        int size = 0;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        ListNode curr = head;
        ListNode prev = head;
        int targetIndex = size - n;
        while (targetIndex-- > 0) {
            prev = curr;
            curr = curr.next;
        }
        if (curr == head) {
            ListNode answer = curr.next;
            curr.next = null;
            return answer;
        } else if (curr.next == null) {
            prev.next = null;
            return head;
        } else {
            prev.next = curr.next;
            curr.next = null;
            return head;
        }
    }
}
