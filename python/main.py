from linked_list import LinkedList
from sorted_list import SortedLinkedList

if __name__ == "__main__":
    # LinkedList: inserts at the head
    lst = LinkedList()
    lst.insert(3)
    lst.insert(1)
    lst.insert(4)
    lst.insert(1)
    lst.insert(5)
    print("Regular LinkedList: ", end="")
    lst.display()
    
    # SortedLinkedList: polymorphic because it's the same method but it has different behavior
    sorted_lst = SortedLinkedList()
    sorted_lst.insert(3)
    sorted_lst.insert(1)
    sorted_lst.insert(4)
    sorted_lst.insert(1)
    sorted_lst.insert(5)
    print("Sorted LinkedList:  ", end="")
    sorted_lst.display()
