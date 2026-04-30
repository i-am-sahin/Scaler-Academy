package DSA_03.LinkedList01;

public class Operations {
    /*
    * • Insert a mode in the linked list
            Given a head node of linked list and B and C
            Create a new node with value B and Insent at Position C.
            and return the head node of
            linked list
    * */
    Node insertNode(Node head, int b, int c){
        Node nn = new Node(b);
        if(head == null || c == 0){
            nn.next = head;
            return nn ;
        }
        Node t = head;
        for(int i = 0; i < c - 1; i++){
            t = t.next;
        }
        nn.next = t.next;
        t.next = nn;
        return head;
    }
}
