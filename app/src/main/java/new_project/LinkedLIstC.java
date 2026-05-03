package new_project;

public class LinkedLIstC {

    class ListNode{
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
        
    }
    
    public ListNode addOne(ListNode head){
        if (head == null) return  new ListNode(1);


        head = reverse(head);

        ListNode curr = head;
        ListNode prev = null;
        int carry = 1;

        while( curr != null && carry > 0){

            int sum = curr.val + carry;
            curr.val = sum % 10;
            carry = sum /10;

            prev = curr;
            curr = curr.next;

        }

        if(carry > 0){
            prev.next = new ListNode(carry);
        }

        return reverse(head);
    }

   public ListNode reverse(ListNode head){

    ListNode prev = null;
    ListNode curr = head;
    ListNode next ;

    while(curr != null){
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    return prev;
   }

    public ListNode addLL( ListNode l1, ListNode l2){

        int carry = 0;

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;


        while(l1 != null || l2 != null || carry >0){

            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;

            int sum = x + y + carry;

            tail.next = new ListNode(sum%10);
            tail = tail.next;
            
            carry = sum/10;

            l1 = (l1!=null) ? l1.next : null;
            l2 = (l2!=null) ? l2.next : null;

            
        }

        return dummy.next;
    }

    public ListNode mergeTwoLists(ListNode l1, ListNode l2){


        ListNode dummy = new ListNode(0);

        ListNode tail = dummy;

        while(l1 != null && l2 != null){

            if (l1.val <= l2.val){
                tail.next = l1;
                l1 = l1.next;
            }else{
                tail.next = l2;
                l2 = l2.next;
            }

            tail = tail.next;
        }

        tail.next = (l1 !=null)? l1 : l2;

        return dummy.next;
    }

    public boolean isCycleExist(ListNode head){
        if(head == null)return false;

        ListNode fast = head;
        ListNode slow = head;

        while(fast!=null && fast.next != null){

            fast = fast.next.next;
            slow = slow.next;

            if(slow == fast) return true;
        }

        return false;
    }

    public ListNode middleNode(ListNode head){
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null &&  fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public ListNode removeNthNode(ListNode head, int n){

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode first = dummy;
        ListNode second = dummy;

        for (int i =0; i <= n; i++){

            first = first.next;
        }

        while(first != null){
            first = first.next;
            second = second.next;
        }

        second.next= second.next.next;

        return dummy.next;
    }
}
