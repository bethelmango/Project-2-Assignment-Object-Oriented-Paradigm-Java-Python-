public class Main {
    public static void main(String[] args) {
        // LinkedList: simply inserts at the head
        LinkedList list = new LinkedList();
        list.insert(3);
        list.insert(1);
        list.insert(4);
        list.insert(1);
        list.insert(5);
        System.out.print("Regular LinkedList: ");
        list.display();
        
        // SortedLinkedList: polymorphism (same method, different behavior)
        SortedLinkedList sortedList = new SortedLinkedList();
        sortedList.insert(3);
        sortedList.insert(1);
        sortedList.insert(4);
        sortedList.insert(1);
        sortedList.insert(5);
        System.out.print("Sorted LinkedList:  ");
        sortedList.display();
    }
}
