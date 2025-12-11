// Definition for singly-linked list
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class AddTwoNumbers {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.val; l1 = l1.next; }
            if (l2 != null) { sum += l2.val; l2 = l2.next; }
            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;
        }

        return dummy.next;
    }

    // Helper method to print a linked list
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) System.out.print(" -> ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Example 1
        ListNode l1 = new ListNode(1, new ListNode(2, new ListNode(3))); // 321
        ListNode l2 = new ListNode(4, new ListNode(5, new ListNode(6))); // 654

        AddTwoNumbers solution = new AddTwoNumbers();
        ListNode result = solution.addTwoNumbers(l1, l2); // 975

        System.out.print("Output: ");
        printList(result); // Prints: 5 -> 7 -> 9

        // Example 2
        ListNode l3 = new ListNode(9);
        ListNode l4 = new ListNode(9);

        ListNode result2 = solution.addTwoNumbers(l3, l4); // 18
        System.out.print("Output: ");
        printList(result2); // Prints: 8 -> 1
    }
}
