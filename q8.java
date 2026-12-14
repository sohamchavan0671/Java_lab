
class Node {
    int val;
    Node next;
    Node prev;
}

public class q8 {
    public static void main(String[] args) {
        int n = 5;
        int arr[] = {1, 2, 3, 2, 1};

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

        Node left = head;
        Node right = prev;

        boolean flag = true;

        while (left != right && left.prev != right) {
            if (left.val != right.val) {
                flag = false;
                break;
            }

            left = left.next;
            right = right.prev;
        }

        if (flag) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
