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

        // Testing deleteNode()
        System.out.println("\n========== Testing deleteNode() ==========");

// Create a fresh linked list for deletion tests
        Node head2 = new Node(10);
        temp = head2;
        temp.next = new Node(20);
        temp = temp.next;
        temp.next = new Node(30);
        temp = temp.next;
        temp.next = new Node(40);
        temp = temp.next;
        temp.next = new Node(50);

        System.out.println("Original list:");
        printLinkedList(head2);

// Test 1: Delete at position 0 (delete head)
        System.out.println("\nTest 1: Delete at position 0 (head):");
        head2 = operations.deleteNode(head2, 0);
        printLinkedList(head2);

// Test 2: Delete at position 1 (middle)
        System.out.println("\nTest 2: Delete at position 1 (middle):");
        head2 = operations.deleteNode(head2, 1);
        printLinkedList(head2);

// Test 3: Delete at position 2 (another middle)
        System.out.println("\nTest 3: Delete at position 2:");
        head2 = operations.deleteNode(head2, 2);
        printLinkedList(head2);

// Test 4: Delete at last position
        System.out.println("\nTest 4: Delete at last position:");
        head2 = operations.deleteNode(head2, 1);
        printLinkedList(head2);

// Test 5: Delete from single node list
        System.out.println("\nTest 5: Delete from single node list:");
        Node singleNode = new Node(100);
        singleNode = operations.deleteNode(singleNode, 0);
        if(singleNode == null) {
            System.out.println("List is now empty (null)");
        } else {
            printLinkedList(singleNode);
        }

// Test 6: Delete from null list
        System.out.println("\nTest 6: Delete from null list:");
        Node nullHead2 = null;
        try {
            nullHead2 = operations.deleteNode(nullHead2, 0);
        } catch (NullPointerException e) {
            System.out.println("ERROR: NullPointerException - deleteNode doesn't handle null head!");
        }


        // Testing reverseLinkedList()
        System.out.println("\n========== Testing reverseLinkedList() ==========");

// Test 1: Reverse a normal list
        System.out.println("\nTest 1: Reverse a normal list:");
        Node head3 = new Node(10);
        temp = head3;
        temp.next = new Node(20);
        temp = temp.next;
        temp.next = new Node(30);
        temp = temp.next;
        temp.next = new Node(40);
        temp = temp.next;
        temp.next = new Node(50);

        System.out.println("Original list:");
        printLinkedList(head3);

        System.out.println("After reversal:");
        head3 = operations.reverseLinkedList(head3);
        printLinkedList(head3);

// Test 2: Reverse the already reversed list (should be back to original order)
        System.out.println("\nTest 2: Reverse the reversed list:");
        head3 = operations.reverseLinkedList(head3);
        printLinkedList(head3);

// Test 3: Reverse a single node list
        System.out.println("\nTest 3: Reverse a single node list:");
        Node singleNode2 = new Node(99);
        System.out.println("Original list:");
        printLinkedList(singleNode2);

        System.out.println("After reversal:");
        singleNode2 = operations.reverseLinkedList(singleNode2);
        printLinkedList(singleNode2);

// Test 4: Reverse a two-node list
        System.out.println("\nTest 4: Reverse a two-node list:");
        Node twoNode = new Node(100);
        twoNode.next = new Node(200);
        System.out.println("Original list:");
        printLinkedList(twoNode);

        System.out.println("After reversal:");
        twoNode = operations.reverseLinkedList(twoNode);
        printLinkedList(twoNode);

// Test 5: Reverse a null list
        System.out.println("\nTest 5: Reverse a null list:");
        Node nullHead3 = null;
        nullHead3 = operations.reverseLinkedList(nullHead3);
        if(nullHead3 == null) {
            System.out.println("List is null (no error)");
        } else {
            printLinkedList(nullHead3);
        }



        // Testing middleOfTheLinkedList()
        System.out.println("\n========== Testing middleOfTheLinkedList() ==========");

// Test 1: Find middle of odd-length list (5 nodes)
        System.out.println("\nTest 1: Find middle of odd-length list (5 nodes):");
        Node head4 = new Node(10);
        temp = head4;
        temp.next = new Node(20);
        temp = temp.next;
        temp.next = new Node(30);
        temp = temp.next;
        temp.next = new Node(40);
        temp = temp.next;
        temp.next = new Node(50);

        System.out.println("List:");
        printLinkedList(head4);
        Node middle = MiddleOfTheLinkedList.middleOfTheLinkedList(head4);
        System.out.println("Middle node value: " + middle.val);

// Test 2: Find middle of even-length list (4 nodes)
        System.out.println("\nTest 2: Find middle of even-length list (4 nodes):");
        Node head5 = new Node(10);
        temp = head5;
        temp.next = new Node(20);
        temp = temp.next;
        temp.next = new Node(30);
        temp = temp.next;
        temp.next = new Node(40);

        System.out.println("List:");
        printLinkedList(head5);
        middle = MiddleOfTheLinkedList.middleOfTheLinkedList(head5);
        System.out.println("Middle node value: " + middle.val);

// Test 3: Find middle of single node list
        System.out.println("\nTest 3: Find middle of single node list:");
        Node singleNode3 = new Node(100);
        System.out.println("List:");
        printLinkedList(singleNode3);
        middle = MiddleOfTheLinkedList.middleOfTheLinkedList(singleNode3);
        System.out.println("Middle node value: " + middle.val);

// Test 4: Find middle of two-node list
        System.out.println("\nTest 4: Find middle of two-node list:");
        Node twoNode2 = new Node(50);
        twoNode2.next = new Node(60);
        System.out.println("List:");
        printLinkedList(twoNode2);
        middle = MiddleOfTheLinkedList.middleOfTheLinkedList(twoNode2);
        System.out.println("Middle node value: " + middle.val);

// Test 5: Find middle of three-node list
        System.out.println("\nTest 5: Find middle of three-node list:");
        Node threeNode = new Node(1);
        threeNode.next = new Node(2);
        threeNode.next.next = new Node(3);
        System.out.println("List:");
        printLinkedList(threeNode);
        middle = MiddleOfTheLinkedList.middleOfTheLinkedList(threeNode);
        System.out.println("Middle node value: " + middle.val);

// Test 6: Find middle of null list
        System.out.println("\nTest 6: Find middle of null list:");
        Node nullHead4 = null;
        middle = MiddleOfTheLinkedList.middleOfTheLinkedList(nullHead4);
        if(middle == null) {
            System.out.println("List is null - returns null");
        } else {
            System.out.println("Middle node value: " + middle.val);
        }

// Test 7: Find middle of large list (10 nodes)
        System.out.println("\nTest 7: Find middle of large list (10 nodes):");
        Node head6 = new Node(1);
        temp = head6;
        for(int i = 2; i <= 10; i++) {
            temp.next = new Node(i);
            temp = temp.next;
        }
        System.out.println("List:");
        printLinkedList(head6);
        middle = MiddleOfTheLinkedList.middleOfTheLinkedList(head6);
        System.out.println("Middle node value: " + middle.val);




    }

}
