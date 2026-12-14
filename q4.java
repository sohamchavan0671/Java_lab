
class Node {
    int val;
    Node next;
    Node prev;
}

public class q4 {
    public static void main(String[] args) {
        int n = 5;
        Node head = null, prev = null;

        for (int i = 1; i <= n; i++) {
            Node newNode = new Node();
            newNode.val = i * 10;
            newNode.next = null;
            newNode.prev = null;

            if (head == null) head = newNode;
            newNode.prev = prev;
            if (prev != null) prev.next = newNode;
            prev = newNode;
        }

        int k = 3;
        Node curr = head;

        for (int i = 1; i < k; i++) {
            curr = curr.next;
        }

        if (curr.prev != null) curr.prev.next = curr.next;
        else head = curr.next;

        if (curr.next != null) curr.next.prev = curr.prev;

        curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }

        System.out.println();

        curr = head;
        while (curr.next != null) curr = curr.next;

        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.prev;
        }
    }
}
