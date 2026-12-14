
class Node {
    int val;
    Node next;
    Node prev;
}

public class q7 {
    public static void main(String[] args) {
        int n = 6;
        int arr[] = {1, 1, 1, 2, 3, 4};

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

        Node curr = head;

        while (curr != null && curr.next != null) {
            if (curr.val == curr.next.val) {
                Node temp = curr.next;
                curr.next = temp.next;

                if (temp.next != null) {
                    temp.next.prev = curr;
                }
            } else {
                curr = curr.next;
            }
        }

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
