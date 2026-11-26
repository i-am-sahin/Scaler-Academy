package DSA_03.LinkedList02;

import DSA_03.LinkedList01.Node;

import java.util.HashSet;
import java.util.Set;

public class main {
    private static Node createList(int[] values, int cycleIndex) {
        if (cycleIndex < -1 || cycleIndex >= values.length) {
            throw new IllegalArgumentException("Invalid cycle index: " + cycleIndex);
        }

        if (values.length == 0) {
            return null;
        }

        Node[] nodes = new Node[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new Node(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }

        if (cycleIndex >= 0) {
            nodes[values.length - 1].next = nodes[cycleIndex];
        }

        return nodes[0];
    }

    private static void printList(Node head) {
        Set<Node> visited = new HashSet<>();

        while (head != null) {
            if (!visited.add(head)) {
                System.out.println(" -> cycle back to " + head.val);
                return;
            }

            System.out.print(head.val);
            head = head.next;
            if (head != null) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    private static void testCycle(String name, int[] values, int cycleIndex) {
        Node head = createList(values, cycleIndex);

        System.out.println("\n" + name);
        System.out.print("List: ");
        printList(head);
        System.out.println("hasCycle: " + new Questions().hasCycle(head));
    }

    public static void main(String[] args) {
        testCycle("Acyclic list", new int[]{1, 2, 3, 4}, -1);
        testCycle("Empty list", new int[]{}, -1);
        testCycle("Single node without a cycle", new int[]{10}, -1);
        testCycle("Single node pointing to itself", new int[]{10}, 0);
        testCycle("Tail points to a middle node", new int[]{1, 2, 3, 4, 5}, 2);
        testCycle("Tail points back to the head", new int[]{6, 7, 8}, 0);
    }
}