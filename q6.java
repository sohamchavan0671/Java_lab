
class Node {
    int val;
    Node next;
    Node prev;
}

public class q6 {
    public static void main(String[] args) {
        int n = 7;
        int arr[] = {2, 2, 10, 8, 4, 2, 5};

        Node head = null, prev = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node();
            newNode.val = arr[i];
            newNode.next = null;
            newNode.prev = null;

            if (head == null) head = newNode;
            newNode.prev = prev;
            if (prev != null) prev.next = newNode;
            prev = newNode;
        }

        int x = 2;
        Node curr = head;

        while (curr != null) {
            Node temp = curr.next;

            if (curr.val == x) {
                if (curr.prev != null) curr.prev.next = curr.next;
                else head = curr.next;

                if (curr.next != null) curr.next.prev = curr.prev;
            }

            curr = temp;
        }

        if (head == null) {
            System.out.println("Empty");
        } else {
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
}
