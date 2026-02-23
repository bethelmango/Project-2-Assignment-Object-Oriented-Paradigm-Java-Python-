# Sorted linked list using inheritance. Overrides insert() to maintain sorted order.
from linked_list import LinkedList, Node


class SortedLinkedList(LinkedList):
    """Sorted variant with overridden insert method."""
    # Adds a value in sorted position (polymorphic because it's the same method name but it has a different behavior).
    def insert(self, value):
        new_node = Node(value)
        if self._head is None or value <= self._head.data:
            new_node.next = self._head
            self._head = new_node
            self._size += 1
            return
        current = self._head
        while current.next is not None and current.next.data < value:
            current = current.next
        new_node.next = current.next
        current.next = new_node
        self._size += 1
    
    # Displays list contents (can be overridden).
    def display(self):
        print("[", end="")
        current = self._head
        while current is not None:
            print(current.data, end="")
            if current.next is not None:
                print(" -> ", end="")
            current = current.next
        print("]")
