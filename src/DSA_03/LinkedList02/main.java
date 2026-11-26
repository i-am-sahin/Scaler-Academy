package DSA_03.LinkedList02;

import DSA_03.LinkedList01.Node;

public class main {
    private static Node createList(int... values) {
        Node head = null;
        Node tail = null;

        for (int value : values) {
            Node node = new Node(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }

    private static void printList(String label, Node head) {
        System.out.print(label + ": ");
        if (head == null) {
            System.out.println("empty");
            return;
        }

        while (head != null) {
            System.out.print(head.val);
            head = head.next;
            if (head != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    private static void simulate(String testName, int... values) {
        System.out.println("\n" + testName);
        Node head = createList(values);

        printList("Before", head);
        head = new Questions().ReArrangeList(head);
        printList("After ", head);
    }

    public static void main(String[] args) {
        simulate("Even-length list", 1, 2, 3, 4, 5, 6, 7, 8);
        simulate("Odd-length list", 1, 2, 3, 4, 5, 6, 7);
        simulate("Single-node list", 42);
        simulate("Two-node list", 10, 20);
        simulate("Empty list");
    }
}