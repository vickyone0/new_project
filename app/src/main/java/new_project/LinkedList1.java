package new_project;



// class Node {
//     int value;
//     Node next;

//     Node (int val){
//         this.value = val;
//         this.next = null;
//     }
// }
public class LinkedList1 {

 public static void printLinkedList(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }

    public static void sizeOfLinkedList(Node head){

        int size = 0;

        Node temp = head;


        while(temp!= null){

            size ++;
            temp = temp.next;
        }

        System.out.println(size);
    }

    public static void insertAtBeg(Node head, int value){

        Node newHead = new Node(value);

        newHead.next = head;

        printLinkedList(newHead);
    }

    public static void insertAtEnd(Node head, int value){
        
        Node newEnd = new Node(value);

        Node temp = head;

        while(temp.next != null){

            temp = temp.next;

        }

        temp.next = newEnd;

        printLinkedList(head);
    }

    public static void insertAtGivenNode(Node head, Node givenNode, int value){


        Node crNode = new Node(value);

        Node temp =head;

        while (temp != givenNode && temp.next != null){
            temp  = temp.next;
        }

        crNode.next = temp.next;
        temp.next = crNode;

        printLinkedList(head);
    }

    public static void insertAtGivenValue(Node head,int givenValue, int value){


        Node creNode = new Node(value);
        Node temp = head;

        while(temp.val != givenValue && temp.next != null){
            temp = temp.next;
        }

        creNode.next = temp.next;
        temp.next =creNode;

        printLinkedList(head);
    }

    public static Node reverseLinkedList(Node head){

        Node prev =null;
        Node temp =head;
        Node next = null;

        while(temp != null){

            next = temp.next;
            temp.next =prev;
            prev = temp;
            temp = next;
        }

       // printLinkedList(prev);
        return prev;
    }

    public static Node middleOfLinkedList(Node head){

        Node fast = head;
        Node slow = head;

        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow =slow.next;
        }
        //System.out.println(slow.val);
        return slow;
        
    }

    public static void isPalidrome(Node head){

        Node middle = middleOfLinkedList(head);


        Node rightHead = reverseLinkedList(middle);

        Node leftHead =  head;
        
        while (rightHead!=null){
        if (rightHead.val != leftHead.val){
            System.out.println("false");
            return;
        }
         rightHead = rightHead.next;
         leftHead = leftHead.next;
    }

    System.out.println("true");
    }

    public  static void removeKthNodeFromEnd(Node head, int k){
        
        
        Node  fast = head;
        Node  slow = head;

        while (k > 0){
            fast =fast.next;
            k--;
        }
        
        while (fast.next != null){
            fast = fast.next;
            slow  = slow.next;
        }
        
        
        slow.next = slow.next.next;

        printLinkedList(head);

        


    }

    public static void  reOrderLinkedList(Node head){
        Node middle = middleOfLinkedList(head);
        Node revNode =  reverseLinkedList(middle);
        middle.next = null;

        Node f = head;
        Node g = revNode;
        Node fNext = null;
        Node gNext = null;

        while(g != null && f!= null){

            fNext = f.next;
            gNext  = g.next;
            

            
            f.next = g;
            g.next = fNext;

            f = fNext;
            g = gNext;

        }

        printLinkedList(head);

    }


    public static void main(String[] args) {
        
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node (6);

        a.next =  b;
        b.next = c;
        c.next = d;
        d.next = e;
        //e.next = f;


        //printLinkedList(a);
        //sizeOfLinkedList(a);
        //insertAtBeg(a, 0);
        //insertAtEnd(a, 6);
        //insertAtGivenNode(a, f, 3);
        //insertAtGivenValue(a, 6, 4);
        //reverseLinkedList(a);
        //middleOfLinkedList(a);
        //isPalidrome(a);
        //removeKthNodeFromEnd(a, 2);
        reOrderLinkedList(a);
    }
}
