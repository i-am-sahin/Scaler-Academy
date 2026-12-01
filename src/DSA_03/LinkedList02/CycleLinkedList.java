package DSA_03.LinkedList02;

import DSA_03.LinkedList01.Node;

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

}
