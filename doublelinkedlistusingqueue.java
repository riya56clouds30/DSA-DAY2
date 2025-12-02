/* Node class for Doubly Linked List */
class Node {  
    int data;        // stores data
    Node next;       // pointer to next node
    Node prev;       // pointer to previous node

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

/* Methods for Doubly Linked List */
class doublelinkedlistMethods {

    private Node head = null;   // first node
    private Node tail = null;   // last node

    /* INSERT AT END */
    public void insertatend(int data) {

        Node newNode = new Node(data);

        if (tail == null) {  // if list is empty
            head = tail = newNode;
            return;
        }

        tail.next = newNode;   // connect old tail to new node
        newNode.prev = tail;   // connect new node back to old tail
        tail = newNode;        // update tail
    }

    /* INSERT AT BEGINNING */
    public void insertatfirst(int data){

        Node newNode = new Node(data);

        if (head == null) {  // if list is empty
            head = tail = newNode;
            return;
        }

        newNode.next = head;   // point new node to old head
        head.prev = newNode;   // old head points back to new node
        head = newNode;        // update head
    }

    /* FORWARD TRAVERSAL */
    public void forwardtraversal() {

        Node temp = head;

        if (temp == null) {
            System.out.println("List is empty");
            return;
        }

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

public   void backwardtraversal(){
    Node temp=tail;

    if(temp==null){
        System.out.println("null");
    }
    while(temp!=null){
        System.out.print(temp.data+"<-");
        temp=temp.prev;
    }
    System.out.println("null");
}
public void deleteatend() {
         if (tail == null) {  // if list is empty
            System.out.println("no data");
            return;
        }
        tail=tail.prev;
         if (tail!=null){
            tail.next=null;
         }  else {
            head=null;
         }
        }
         public void deleteatfirst(){
            if(head==null){
                System.out.println("no data");
                return;
            }
        
            head=head.next;
            if(head!=null){
                head.prev=null;

            }
            else{
                tail=null;
            }
         }
        }



/* MAIN CLASS */
public class doublelinkedlistusingqueue {
    public static void main(String[] args) {

        doublelinkedlistMethods dll = new doublelinkedlistMethods();

        // Insert at beginning
        dll.insertatfirst(30);
        dll.insertatfirst(20);
        dll.insertatfirst(10);

        // Insert at end
        dll.insertatend(40);
        dll.insertatend(50);

        System.out.println("Forward Traversal:");
        dll.forwardtraversal();
        System.out.println("backward traversal");
        dll.backwardtraversal();
       //delete at end
       dll.deleteatend();
        System.out.println("\nAfter deleting at end:");
        dll.forwardtraversal();
        dll.deleteatfirst();
        System.out.println("\nAfter deleting at first:");
        System.out.println();
        dll.forwardtraversal();
    }
}


