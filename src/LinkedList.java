import java.util.Iterator;

/**
 * LinkedList class declaration
 */
public class LinkedList<E> implements ListADT<E> {
    private final Node<E> head; // Sentinel head.
    private final Node<E> tail; // Sentinel tail.
    private int size; // The is how many nodes are in the LinkedList.

    /**
     * Node class declaration of inner LinkedList class.
     */
    private static class Node<E> {  
        private E element;
        private Node<E> next;
        private Node<E> prev;

        /**
         * Node Constructor
         * @param element - Passes the element data to the node.
         */
        Node(E element) {
            this.element = element;
            this.next = null;
            this.prev = null;
        }
    }

    /**
     * LinkedList constructor that sets up head and tail nodes with pointers. 
     *  */ 
    public LinkedList() {
        head = new Node<E>(null); // Assigns a node to the head
        tail = new Node<E>(null); // Assigns a node to the tail.
        head.next = tail; // Heads next node is now tail.
        tail.prev = head; // Tails previous node is now head.
        size = 0; // Sets the size to 0 on construction.
    }

    /**
     * Returns the LinkedList iterator for usage in other classes.
     */
    @Override
    public Iterator<E> iterator() {
        return new LinkedListIterator();
    }

    /**
     * LinkedListIterator class declaration implementing the Iterator for traversal of lists.
     */
    private class LinkedListIterator implements Iterator<E> {
        private Node<E> current = head.next; // Each iterator instance gets its own current pointer starting at head.next (The first node)

        /**
         * Returns true if next() would return an element rather then throwing an exception.
         *  */
        @Override
        public boolean hasNext() {
            if (current == tail) {
                return false;
            }
            else {
                return true;
            }
        }

        // For iterating through the nodes. If there is a next node, go to it, grab the element and go to the next one. etc.
        @Override
        public E next() {
            if (hasNext() == false) { // Checks to see if there is another element to iterate over.
                throw new IllegalStateException("No elements found");
            }
            else {
                E element = current.element; // assigns the current nodes element as the element value to return.
                current = current.next; // moves current forward to the next node.
                return element; // This returns the saved element to the caller.
            }
        }
    }

    // Helper method for boundary checking.
    public void checkBounds(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    // For operations that must refer to an existing element
//     private void checkIndex(int index) {
//         if (index < 0 || index >= size) {
//             throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
//         }
//     }

// // For insertions where "end" is allowed
//     private void checkPosition(int index) {
//         if (index < 0 || index > size) {
//             throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
//         }
//     }

    /**
     * Helper method.
     * Node Navigator to get the element at any given index number.
     * @param index - Index of the node to find.
     * @return element of node at given index.
     */
    private Node<E> nodeNavigator(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index < (size/2)) { // if the index number is less then half the size of the list, start from the front.
            Node<E> current = head.next; // Assigns current to the head end of the list.
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            return current;
        }

        else { // if the index number is more then half the size of the list, start from the tail. 
            Node<E> current = tail.prev; // Assigns current to the tail end of the list.
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
            return current;
        }
    }

    @Override
    public boolean add(int index, E element) {
        // Checks to see if index is out of bounds.
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        // if index is 0, insert just after the head sentinel.
        if (index == 0) {
            return addFirst(element);
        }

        // if index == size of the list, insert just before the tail sentinel.
        if (index == size) {
            return addLast(element);
        }
        Node<E> current = nodeNavigator(index);
        Node<E> node = new Node<E>(element);
        node.next = current;
        node.prev = current.prev;
        current.prev.next = node;
        current.prev = node;
        size++;
        return true;
    }

    /**
     * Inserts the element at the front of the list.
     * @param element - The element to make a node from.
     * @return true if node was inserted at the front of the list.
     */
    @Override
    public boolean addFirst(E element) {
        Node<E> node = new Node<E>(element);
        node.next = head.next; // The new nodes next points to what used to be the first node
        node.prev = head; // The new nodes previous points to the sentinel head
        head.next.prev = node; // The old first node now points back to the new node.
        head.next = node; // The heads next pointer is now pointing to the new node.
        size++;
        return true;
    }
    
    /**
     * Inserts the element at the end of the list.
     * @param element - The element to make a node from.
     * @return true if node was inserted at the end of the list.
     */
    @Override
    public boolean addLast(E element) {
        Node<E> node = new Node<E>(element);
        node.prev = tail.prev; // The new nodes previous points to what used to be the last node.
        node.next = tail; // The new nodes next points to the sentinel tail.
        tail.prev.next = node; // The old last real node now points forward to the new node.
        tail.prev = node; // The tails previous pointer now points back to the new node.
        size++;
        return true;
    }

    /**
     * Checks to see if there is a specific element in the list.
     * @param element - Element to be searched for.
     * @return true if element value is equivalent to searched value.
     */
    @Override
    public boolean contains(E element) {
        Iterator<E> iterator = iterator();
        while (iterator.hasNext()) {
            E data = iterator.next();
            if ((element == null && data == null) || (element != null && element.equals(data))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public E get(int index) {
        return nodeNavigator(index).element; // Will return the element of the node at the index location.
    }

    @Override
    public E head() {
        if (isEmpty()) {
            throw new IllegalStateException("No elements found");
        }
        return head.next.element;
    }

    @Override
    public E tail() {
        if (isEmpty()) {
            throw new IllegalStateException("No elements found");
        }
        return tail.prev.element;
    }

    @Override
    public E removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("No elements found");
        }
        Node<E> firstNode = head.next; // First real node.
        E elementRemoved = firstNode.element; // Grabs link before removing it.
        // Unlink
        head.next = firstNode.next;
        firstNode.next.prev = head;

        // Nulling fields for cleanup
        firstNode.element = null;
        firstNode.next = null;
        firstNode.prev = null;

        size--; // List size shrinks
        return elementRemoved;
    }

    @Override
    public E removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("No elements found");
        }
        Node<E> lastNode = tail.prev; // Last real node.
        E elementRemoved = lastNode.element; // Grabs link before removcing it

        //Unlinks
        tail.prev = lastNode.prev;
        lastNode.prev.next = tail;

        // Clear fields for garbage cleanup
        lastNode.element = null;
        lastNode.next = null;
        lastNode.prev = null;

        size--;
        return elementRemoved;
    }

    @Override
    public E remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index number outside of list size boundary");
        }
        if (index == size-1) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        
        Node<E> nodeToRemove = nodeNavigator(index);
        E elementRemoved = nodeToRemove.element;

        // Instances variables of next and prev allow for relinking nodes after removal.
        Node<E> next = nodeToRemove.next;
        Node<E> prev = nodeToRemove.prev;

        // Points nodes to their new destinations.
        next.prev = prev;
        prev.next = next;

        // Clears up fields for garbage cleanup
        nodeToRemove.element = null;
        nodeToRemove.next = null;
        nodeToRemove.prev = null;

        size--;
        return elementRemoved;
    }

    /**
     * Checks to see if list is empty.
     * @return True if the list is empty.
     */
    @Override
    public boolean isEmpty() {
        if (size == 0) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public int size() {
        return size;
    }

    // Unlinks all nodes in the list, therefore unreachable. Garbage collection can clean it up.
    @Override
    public void clear() {
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

}
