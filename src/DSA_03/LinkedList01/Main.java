package DSA_03.LinkedList01;

public class Main {
    public static void printLinkedList(Node head){
        while(head.next != null){
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.print(head.val);
        System.out.println();
    }
    public static void main() {
//        Student s1 = new Student(34,78);
//        System.out.println("Before");
//        System.out.println(s1.m1);
//        System.out.println(s1.m2);
//        System.out.println("After");
//        s1.m1 = 99;
//        System.out.println(s1.m1);
//        System.out.println(s1.m2);
//        System.out.println(s1);


        Node head = new Node(40); // #Ad 1
        Node temp = head;

        temp.next = new Node(50); // #Ad2
        temp = temp.next;

        temp.next = new Node(60); // #Ad 3
        temp = temp.next;

        temp.next = new Node(70); // #Ad 4
        temp = temp.next;

        temp.next = new Node(80); // #Ad 5
        temp = temp.next;

        temp.next = new Node(57); // Ad 6
        printLinkedList(head);
//        SizeOfLinkedList sizeOfLinkedList = new SizeOfLinkedList();
        int size = SizeOfLinkedList.sizeOfLinkedList(head);
        System.out.println(size);

        //Checking insertNode()
        Operations operations = new Operations();


// Test 1: Insert at position 0 (beginning)
        head = operations.insertNode(head, 100, 0);
        System.out.println("After inserting 100 at position 0:");
        printLinkedList(head);

// Test 2: Insert at position 2 (middle)
        head = operations.insertNode(head, 200, 2);
        System.out.println("After inserting 200 at position 2:");
        printLinkedList(head);

// Test 3: Insert at the end
        head = operations.insertNode(head, 300, size + 1);
        System.out.println("After inserting 300 at the end:");
        printLinkedList(head);

        // Test with null linked list
        System.out.println("\nTesting with NULL linked list:");
        Node nullHead = null;
        nullHead = operations.insertNode(nullHead, 999, 0);
        System.out.println("After inserting 999 into null list:");
        printLinkedList(nullHead);






    }

}
