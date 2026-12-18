import java.util.Scanner;

class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
        this.next = null;
    }
}

public class RemoveNthFromEnd {
    static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy;
        ListNode slow = dummy;

        // Move fast pointer n + 1 steps ahead
        for (int i = 0; i <= n; i++) {
            if (fast == null) return head; // In case n is larger than list length
            fast = fast.next;
        }

        // Move both pointers until fast reaches the end
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // Skip the target node
        slow.next = slow.next.next;
        return dummy.next;
    }

    static void printList(ListNode head) {
        StringBuilder sb = new StringBuilder();
        ListNode curr = head;
        while (curr != null) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(curr.data);
            curr = curr.next;
        }
        System.out.println("Output: " + sb.toString());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter comma-separated integers (e.g., 7, 6, 2, 9, 5, 1):");
        String[] parts = sc.nextLine().split(",");

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (String part : parts) {
            tail.next = new ListNode(Integer.parseInt(part.trim()));
            tail = tail.next;
        }

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        ListNode updatedHead = removeNthFromEnd(dummy.next, n);
        printList(updatedHead);
        sc.close();
    }
}