class Node {
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class CircularOperations {
    private Node head = null;

    // Insert at end
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) { // empty list
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;
        while (temp.next != head) { // go to last node
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;
    }

    // Insert at beginning
    public void insertatfirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;

        // Go to last node
        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;   // last node → new node
        newNode.next = head;   // new node → old head
        head = newNode;        // update head
    }

    // Delete first node
    public void deleteAtFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        // Only one node
        if (head.next == head) {
            head = null;
            return;
        }

        Node temp = head;

        // Find last node
        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = head.next;  // last node → second node
        head = head.next;       // update head
    }

    // Delete last node
    public void deleteatlast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        // only one node
        if (head.next == head) {
            head = null;
            return;
        }

        Node temp = head;

        // find second-last node
        while (temp.next.next != head) {
            temp = temp.next;
        }

        temp.next = head;  // second-last → head
    }

    // Insert at specific position (1-based index)
    public void insertatparticularposition(int data, int pos) {

        if (pos == 1) {
            insertatfirst(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;

        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;

            // If we loop back to head before reaching the position → invalid
            if (temp == head) {
                System.out.println("Position out of bounds");
                return;
            }
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }
//delete at specific position
public void deleteatparticularposition(int pos) {
    if (head==null){
        System.out.println("NO DATA");
    }
    if (head.next == head) {
            head = null;
            return;
        }

        if (pos == 1) {
            deleteatparticularposition(1);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1; i++) {
            temp = temp.next;

            // If we loop back to head before reaching the position → invalid
            if (temp == head) {
                System.out.println("position is empty");
                return;
            }
        }
        temp=temp.next.next;
    }
    // Display list
    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println();
    }
}

public class circularlinkedlist {
    public static void main(String[] args) {

        CircularOperations list = new CircularOperations();

        list.insertAtEnd(10);
        list.insertAtEnd(50);
        list.insertAtEnd(20);
        System.out.println("After insertion at end:");
        list.display();

        list.insertatfirst(40);
        System.out.println("After insertion at first:");
        list.display();

        list.insertatparticularposition(60, 1);
        System.out.println("After insertion at position 1:");
        list.display();

        list.deleteAtFirst();
        System.out.println("After delete at first:");
        list.display();
        list .deleteatlast();
        System.out.println("after deletionatlast");
        list.display();
        list.deleteatparticularposition(1);
        System.out.println("deleteatparticularposition");
        list.display();
    }
}
