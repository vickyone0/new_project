package new_project;


class Node {
    int val;
    Node next;
    Node(int val){
        this.val = val;
        this.next = null;
    }
}

public class LinkedLIst {

    public static Node heads;
    public static Node tail;

    public static void printLinkedList(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.val);
            temp=temp.next;
        }
    }

    public static void sizeOfLinkedList(Node head){
        Node temp= head;
        int size= 0;
        while(temp!=null){
            size++;
            temp=temp.next;
        }
        System.out.println(size);
    }


    public static Node insertAtBeg(Node h,int value){

        Node newNode = new Node(value);
        newNode.next = h;
        heads = newNode;
        return heads;
    }

    public static void insertAtEnd(Node h, int value){

        Node temp = h;
        while (temp.next!=null){
            temp=temp.next;
        }
        Node newNode = new Node(value);

        temp.next = newNode;

    }

    public static void insertAtGivenNode(int value, Node givenNode){

        Node newNode= new Node(value);
        newNode.next = givenNode.next;

        givenNode.next = newNode;
    }


    public static Node reverseNode(Node head){


        Node prev = null;
        Node temp = head;
        Node next ;

        while(temp!= null){

            next = temp.next;
            temp.next= prev;
            prev = temp;
            temp = next;
        }
        
        return prev;
    }



    public static Node middleNode(Node head) {

        Node fast = head;
        Node slow = head;

        while(fast != null && fast.next != null){
            fast= fast.next.next;
            slow = slow.next;
        }

        return slow;
    }


    public static boolean isPalidrome(Node head){

        Node middle = middleNode(head);
        Node newHead = middle.next;
        middle.next = null;

        newHead=reverseNode(newHead);

        Node h1= head;
        Node h2= newHead;

        boolean ans = true;

        while(h1 != null && h2!= null){

            if (h1.val != h2.val){

                ans = false;
                break;

            }

            h1 = h1.next;
            h2 = h2.next;

        }

        return ans;

    }

    public static Node removeKthNode(Node head, int k){

        Node fast = head;
        Node slow = head;

        while(k >0) {
            fast = fast.next;
            k--;
        }

        if (fast == null){
            return head.next;
        }

        while(fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }

        slow.next=slow.next.next;
        return head;
    }

    public static void reOrderLinkedList(Node head){

        Node middle = middleNode(head);
        Node newHead = middle.next;
        middle.next = null;

        newHead = reverseNode(head);

        Node h1 = head;
        Node h2 = newHead;

        Node f1 = null;
        Node f2 = null;

        while(h1 != null && h2 != null){
            f1 = h1.next;
            f2 = h2.next;

            h1.next = h2;
            h2.next = f1;

            h1 = f1;
            h2 = f2;
        }
    }

    
    public static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        Node e=new Node(50);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e; 
        heads = a;
        tail = b;
       
        sizeOfLinkedList(a);

        //insertAtBeg(head, 100);
        //insertAtEnd(head,101);
        //insertAtGivenNode(53, c);
        //head = reverseNode(head);
        boolean answ = isPalidrome(heads);
        //removeKthNode(head, 2);
        reOrderLinkedList(heads);
        printLinkedList(heads);
        System.out.println(answ);
    }
}
