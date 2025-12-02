/* Node class for Linked List */
class Node {  
    int data;      // stores value
    Node next;     // pointer to next node

    Node(int data) {
        this.data = data;
        this.next = null;    // next initially null
    }
}

/* Queue implementation using Linked List */
class QueueMethods {

    private Node front = null;  // front of queue (deletion happens here)
    private Node rear = null;   // rear of queue (insertion happens here)

    // FUNCTION TO INSERT ELEMENT AT REAR (ENQUEUE)
    public void enQueue(int data) {

        Node newNode = new Node(data);  // create new node

        // CASE 1: Queue is empty → front and rear both become newNode
        if (rear == null) {
            front = rear = newNode;
            return;   // IMPORTANT: end function
        }

        // CASE 2: Queue is not empty → attach newNode at end
        rear.next = newNode;  // link old rear to newNode
        rear = newNode;       // update rear pointer
    }

    // FUNCTION TO DELETE ELEMENT FROM FRONT (DEQUEUE)
    public void deQueue() {

        if (front == null) {                   // queue empty
            System.out.println("Queue is empty");
            return;
        }

        front = front.next;                    // move front to next node

        if (front == null) {                   // queue became empty
            rear = null;
        }
    }

    // FUNCTION TO PRINT FRONT ELEMENT
    public void frontvalue() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Front value = " + front.data);
    }

    // FUNCTION TO DISPLAY ENTIRE QUEUE
    public void display() {
        Node temp = front;

        while (temp != null) {                 // traverse list
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");            // end of queue
    }
}

public class Queue {
    public static void main(String args[]) {

        QueueMethods q = new QueueMethods();  // create queue object

        q.enQueue(10);   // insert 10
        q.enQueue(20);   // insert 20
        q.enQueue(30);   // insert 30

        q.display();     // show queue

        q.deQueue();     // delete front element

        System.out.println("After deletion:");
        q.frontvalue();  // show front element
    }
}
