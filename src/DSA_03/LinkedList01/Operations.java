package DSA_03.LinkedList01;

public class Operations {
    /*
    * • Insert a node in the linked list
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

    /*
    Given head node of a linkedlist and int B, delete node at position B.
    */
    Node deleteNode(Node head, int b){
        if(head == null|| b == 0){
            if(head == null)return null;
            return head.next;
        }
        Node t = head;
        for(int i = 0; i < b-1; i++){
            t = t.next;
        }
        if(t.next != null){
            t.next = t.next.next;
        }

        else{
            t.next = null;
        }
        return head;
    }

    /*
    Reverse the linked list. return the head node of the reversed linked list.
        Note: no extra space and no node-data modification
     */
    public static Node reverseLinkedList(Node head){
        Node rh = null;
        while (head != null){
            Node t = head;
            head = head.next;
            t.next = rh;
            rh = t;
        }
        return rh;
    }
}
