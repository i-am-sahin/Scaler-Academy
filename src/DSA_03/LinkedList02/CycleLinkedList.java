package DSA_03.LinkedList02;

import DSA_03.LinkedList01.Node;

import java.util.HashSet;
import java.util.Set;

public class CycleLinkedList {
    Boolean detectCycle(Node head){
        if  (head == null){
            return false;
        }
        Node s = head;
        Node f = head;
        while (f.next != null && f.next.next != null){
            s = s.next;
            f = f.next.next;
            if (s == f){
                return true;
            }

        }
        return  false;
    }

    Node findStartOfTheCycle(Node head){
        if  (head == null){
            return null;
        }
        boolean isCycle = false;
        Node s = head;
        Node f = head;
        while (f.next != null && f.next.next != null){
            s = s.next;
            f = f.next.next;
            if (s == f){
                isCycle =  true;
                break;
            }

        }
        if(isCycle == false){
            return null;
        }
        Node p1 = head;
        Node p2 = s;
        while (p1 != p2){
            p1 = p1.next;
            p2 = p2.next;
        }
        return p1;

    }
    Node breakTheCycle(Node head){

        Node startOfCycle = findStartOfTheCycle(head);
        if (startOfCycle == null) {
            return head; // Empty or acyclic list
        }
        Node last = startOfCycle;
        while (last.next != startOfCycle){
            last = last.next;
        }
        last.next = null;
        return startOfCycle;

    }

    private static void printList(String label, Node head) {
        System.out.print(label + ": ");
        Set<Node> visited = new HashSet<>();

        while (head != null && visited.add(head)) {
            System.out.print(head.val);
            head = head.next;
            if (head != null && !visited.contains(head)) {
                System.out.print(" -> ");
            }
        }

        if (head != null) {
            System.out.println(" -> cycle back to " + head.val);
        } else {
            System.out.println();
        }
    }
    Node intersectionOfTwoLinkedList(Node headA, Node headB){


        if(headA == null){
            return headB;
        }
        if (headB == null){
            return headA;
        }
        Node p1 = headA;
        int l1 = 0, l2 = 0;
        Node p2 = headB;
        while (p1.next != null){
            l1++;
            p1 = p1.next;
        }
        while (p2.next != null) {
            l2++;
            p2 = p2.next;
        }
        if(l1 > l2){
            p1.next = headB;
            Node ans =  findStartOfTheCycle(headA);
            p1.next = null;
            return ans;
        }else {
            p2.next = headA;
            Node ans = findStartOfTheCycle(headB);
            p2.next = null;
            return ans;
        }


    }

    public static void main(String[] args) {
        CycleLinkedList tester = new CycleLinkedList();

        System.out.println("Acyclic list:");
        Node a1 = new Node(1);
        Node a2 = new Node(2);
        Node a3 = new Node(3);
        Node a4 = new Node(4);
        a1.next = a2;
        a2.next = a3;
        a3.next = a4;

        printList("List", a1);
        System.out.println("Has cycle: " + tester.detectCycle(a1));
        System.out.println("Cycle starts at: " + tester.findStartOfTheCycle(a1));
        tester.breakTheCycle(a1);
        printList("After breakTheCycle", a1);

        System.out.println("\nCycle back to a middle node:");
        Node b1 = new Node(10);
        Node b2 = new Node(20);
        Node b3 = new Node(30);
        Node b4 = new Node(40);
        b1.next = b2;
        b2.next = b3;
        b3.next = b4;
        b4.next = b2;

        printList("List", b1);
        System.out.println("Has cycle: " + tester.detectCycle(b1));
        Node cycleStart = tester.findStartOfTheCycle(b1);
        System.out.println("Cycle starts at: " + (cycleStart == null ? "none" : cycleStart.val));
        tester.breakTheCycle(b1);
        System.out.println("Has cycle after breaking: " + tester.detectCycle(b1));
        printList("After breakTheCycle", b1);

        System.out.println("\nCycle back to the head:");
        Node c1 = new Node(100);
        Node c2 = new Node(200);
        Node c3 = new Node(300);
        c1.next = c2;
        c2.next = c3;
        c3.next = c1;

        printList("List", c1);
        System.out.println("Has cycle: " + tester.detectCycle(c1));
        Node headCycleStart = tester.findStartOfTheCycle(c1);
        System.out.println("Cycle starts at: "
                + (headCycleStart == null ? "none" : headCycleStart.val));
        tester.breakTheCycle(c1);
        System.out.println("Has cycle after breaking: " + tester.detectCycle(c1));
        printList("After breakTheCycle", c1);

        System.out.println("\nEmpty list:");
        Node empty = null;
        System.out.println("Has cycle: " + tester.detectCycle(empty));
        System.out.println("Cycle starts at: " + tester.findStartOfTheCycle(empty));
        tester.breakTheCycle(empty);
        printList("List", empty);


    }
}
