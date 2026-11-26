package DSA_03.LinkedList02;

import DSA_03.LinkedList01.MiddleOfTheLinkedList;
import DSA_03.LinkedList01.Node;
import DSA_03.LinkedList01.Operations;

import java.util.HashSet;


public class Questions {
    // T.C : O(N + M) -> N & M is the length of head1 & head2.
    public Node mergeTwoSortedLinkedList(Node head1, Node head2){
        Node h = null;
        Node t = null;

        if(head1 == null){
            return head2;
        }
        if(head2 == null){
            return head1;
        }
        if(head1.val < head2.val){
            h = head1;
            t = h;
            head1 = head1.next;
        }else {
            h = head2;
            t = h;
            head2 = head2.next;
        }

        //If one of them is null, then we stop
        while (head1 != null && head2 != null){
            if(head1.val < head2.val){
                t.next = head1;
                head1 = head1.next;
            }else  {
                t.next = head2;
                head2 = head2.next;
            }
            t = t.next;

        }
        // Attaching The Remaining part.
        if (head1 != null){
            t.next = head1;
        }else {
            t.next = head2;
        }
        return h;
    }

    /*
    example : 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8
    output :  1 -> 8 -> 2 -> 7 -> 3 -> 6 -> 4 -> 5

    example : 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7
    output :  1 -> 7 -> 2 -> 6 -> 3 -> 5 -> 4
     */


    /*
    Approach : i) Get the middle of the linked list.Then create two linked list from the middle node.
               ii) Reverse the second half of the linked list.
               iii) Merge the two halves of the linked list.
     */


    Node ReArrangeList(Node h){
        if(h == null){
            return null;
        }
        // Step 1 : Get the middle of the linked list.
        Node f = h;
        Node s = h;
        while (f != null && f.next != null) {
            f = f.next.next;
            s = s.next;
        }
        Node h2 = s.next;
        s.next = null;
        // Step 2 : Reverse the second half of the linked list.
        h2 = Operations.reverseLinkedList(h2);
        // Step 3 : Merge the two halves of the linked list.
        Node left = h;
        Node right = h2;
        while(left != null && right != null){
            Node t1 = left.next;
            Node t2 = right.next;
            left.next = right;
            right.next = t1;
            left = t1;
            right = t2;
        }
    return h;
    }

    /*
    LinkedList Cycle Detection
    Approach 1 : Using HashSet
     */
    public boolean hasCycle(Node head){
        if(head == null){
            return false;
        }
        HashSet<Node> set = new HashSet<Node>();
        while (head != null){
            if(set.contains(head)){
                return true;
            }
            set.add(head);
            head = head.next;
        }
        return false;
    }
}
