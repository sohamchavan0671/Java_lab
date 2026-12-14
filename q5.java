
class Node {
    int val;
    Node next;
    Node prev;
}

public class q5 {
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

        Node curr = head;
        Node newHead = null;

        while (curr != null) {
            Node temp = curr.next;
            curr.next = curr.prev;
            curr.prev = temp;
            newHead = curr;
            curr = temp;
        }

        head = newHead;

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
