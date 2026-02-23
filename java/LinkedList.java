// Singly linked list using OOP. Demonstrates encapsulation, inheritance, and polymorphism.
public class LinkedList implements List {
    private Node head;
    private int size;
    
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    // Adds a value at front of list (overrideable, hence polymorphic).
    @Override
    public void insert(int value) {
        head = new Node(value, head);
        size++;
    }

    // Gets list size.
    @Override
    public int size() {
        return size;
    }
    
    // Displays list contents. This method can also be overridden.
    @Override
    public void display() {
        System.out.print("[");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println("]");
    }
    
    // Protected helpers for subclasses to access private fields.
    protected Node getHead() { return head; }
    protected void setHead(Node newHead) { this.head = newHead; }
    protected void incrementSize() { this.size++; }
}
