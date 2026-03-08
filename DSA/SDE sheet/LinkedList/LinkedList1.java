import java.util.*;

class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
    Node(int data,Node next){
        this.data = data;
        this.next = next;
    }
}
class Solution{
    public Node insertAtHead(int val,Node head){
        Node newNode = new Node(val,head);
        return newNode;
    }
    public Node deleteLastNode(Node head){
        Node temp = head;
        if(temp==null || temp.next == null) return null;
        while (temp!=null && temp.next != null ) {
            if(temp.next.next == null){
                temp.next = null;
            }
            temp = temp.next;
        }
        return head;
    }
    public int findLength(Node head){
        int count = 0;
        Node temp = head;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        return count;
    }
    public Node reverse(Node h){
        Node ans = null;
        Node head = h;
        while(head != null){
            Node temp = head;
            temp.next = ans;
            ans = temp;
            head = head.next;
            //Node next = head.next;
//            head.next = ans;
//            ans = head;
//            head = next;
        }
        return ans;
    }

    public boolean searchElement(Node head,int val){
        Node temp = head;
        while(temp!=null){
            if(temp.data == val) return true;
            temp= temp.next;
        }
        return false;
    }

    public Node findMiddle(Node head){
        Node fast = head;
        Node slow = head;

        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public Node oddEvenOrder(Node head){
        Node odd = head;
        Node even = head.next;

        Node evenHead = even;

        while(even!=null && even.next!=null){
            odd.next = odd.next.next;
            odd = odd.next;

            even.next = even.next.next;
            even = even.next;
        }

        odd.next = evenHead;
        return head;
    }


    public void printList(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data +" ");
            temp = temp.next;
        }
        System.out.println();
    }
}

class LinkedList1{
    public static void main(String[] args){

        Solution obj = new Solution();
        Node head = new Node(2);
        head.next = new Node(3);
        head.next.next = new Node(4);
        head.next.next.next = new Node(5);
        obj.printList(head);
        head = obj.insertAtHead(1,head);
        obj.printList(head);
        head = obj.deleteLastNode(head);
        obj.printList(head);
        System.out.println("Length: "+ obj.findLength(head));
        System.out.println("search element: "+ obj.searchElement(head,3));
        System.out.println("middle Element: ");
        Node mid = obj.findMiddle(head);
        obj.printList(mid);

        Node oddEven = obj.oddEvenOrder(head);
        obj.printList(oddEven);

        Node reverse = obj.reverse(head);
        obj.printList(reverse);


    }
}