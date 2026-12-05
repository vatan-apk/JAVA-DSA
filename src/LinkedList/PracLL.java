

class Node{
    int data;
    Node next;
    Node(int data){
        this.data= data;
        this.next = null;
    }
}

public class PracLL{

public static void print(Node node){
Node temp = node;
while(temp!=null) { 
    System.out.println(temp.data);
    temp = temp.next;
}


}

static  Node insertFirst(Node head,int val){
Node newNode = new Node(val);
newNode.next = head;
return newNode;
}

static Node insertLast(Node head,int val){
    Node newNode = new Node(val);
    if(head == null){
        return newNode;
    }
    Node temp = head;
    while(temp!=null){
        temp=temp.next;
    }
    temp.next=newNode;
    return head;
}

static Node deleteFirst(Node head){
    Node temp = head;
    temp.next = temp.next.next;
    return head;
}

static Node deleteLast(Node head){
    if(head==null || head.next == null){
        return null;
    }
    Node temp= head;
    while(temp.next.next!=null){
    temp = temp.next;
    }
    temp.next= null;
    return head;
}
 public ListNode deleteKthNode(ListNode head, int k) {
    if(head==null || k<=0){
        return head;
    }
    if(k==1){
        return head.next;
    }
    //kth node
    int count=1;
    Node temp = head;

    while(count<k-1 && temp!=null){
    temp = temp.next;
    count++;
    }

    if(temp==null || temp.next==null){
        return head;
    }
    temp.next = temp.next.next;
    return head;
     
    }

public static void main(String[] args) {
    Node first = new Node(1);
    Node second = new Node(2);
    Node third = new Node(3);
    Node forth = new Node(4);

    first.next = second;
    second.next = third;
    third.next= forth;
    forth.next = null;
    
    print(first);
}



}