package DSA_03.LinkedList01;
//Given Head of a LinkedList,return size of it.
public class SizeOfLinkedList {
    public static int sizeOfLinkedList(Node head){
        Node t = head;
        int size = 0;
        while(t != null){
            size++;
            t = t.next;
        }
        return size;
    }
}
