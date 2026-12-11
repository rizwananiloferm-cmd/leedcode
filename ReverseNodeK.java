
class ReverseNodeKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode current = head;
        int count = 0;

        // Check whether k nodes are available
        while (current != null && count < k) {
            current = current.next;
            count++;
        }

        if (count == k) {
            current = reverseKGroup(current, k);

            // Reverse k nodes
            while (count > 0) {
                ListNode temp = head.next;
                head.next = current;
                current = head;
                head = temp;
                count--;
            }

            head = current;
        }

        return head;
    }
}
