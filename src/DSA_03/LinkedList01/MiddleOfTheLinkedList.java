package DSA_03.LinkedList01;

public class MiddleOfTheLinkedList {
    public static Node middleOfTheLinkedList(Node head){
        if(head == null)return null;
        Node s = head, f = head;
        while (f.next != null && f.next.next != null){
            s = s.next;
            f = f.next.next;
        }
        return s;
    }
}
