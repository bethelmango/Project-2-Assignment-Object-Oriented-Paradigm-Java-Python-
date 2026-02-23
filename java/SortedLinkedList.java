// Sorted linked list using inheritance. Overrides insert() to maintain sorted order.
public class SortedLinkedList extends LinkedList {
    
    // Adds a value in sorted position (polymorphic because it's the same method name but it has a different behavior).
    @Override
    public void insert(int value) {
        Node newNode = new Node(value);
        
        // Empties list or inserts at head
        if (getHead() == null || value <= getHead().data) {
            newNode.next = getHead();
            setHead(newNode);
            incrementSize();
            return;
        }
        
        // Finds the correct position
        Node current = getHead();
        while (current.next != null && current.next.data < value) {
            current = current.next;
        }
        
        // Inserts in the middle or at end, depending on where it belongs
        newNode.next = current.next;
        current.next = newNode;
        incrementSize();
    }
    
    // Displays list contents.
    @Override
    public void display() {
        System.out.print("[");
        Node current = getHead();
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println("]");
    }
}
