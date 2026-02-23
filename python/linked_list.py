# Singly linked list using OOP. Demonstrates encapsulation, inheritance, and polymorphism.
class Node:
    """Node holding data and next reference."""
    def __init__(self, data, next_node=None):
        self.data = data
        self.next = next_node
    
    def __str__(self):
        return str(self.data)


class LinkedList:
    """LinkedList class with private data."""
    def __init__(self):
        self._head = None
        self._size = 0
    
    # Adds a value at front of list (can be overridden).
    def insert(self, value):
        self._head = Node(value, self._head)
        self._size += 1
    
    # Gets the list size.
    def size(self):
        return self._size
    
    # Displays the list contents. This method can also be overridden.
    def display(self):
        print("[", end="")
        current = self._head
        while current is not None:
            print(current.data, end="")
            if current.next is not None:
                print(" -> ", end="")
            current = current.next
        print("]")
