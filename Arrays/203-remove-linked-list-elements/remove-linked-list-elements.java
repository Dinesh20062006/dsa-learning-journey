class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode curr = dummy;

        while (curr.next != null) {
            if (curr.next.val == val) {
                curr.next = curr.next.next; // Delete node
            } else {
                curr = curr.next; // Move forward only if no deletion happened
            }
        }

        return dummy.next;
    }
}
